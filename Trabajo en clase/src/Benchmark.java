import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/**
 * Lab 09 - Search Benchmark.
 * Compares linear search (unsorted data) and binary search (sorted data)
 * on datasets of 100; 1,000; 10,000; 100,000 and 1,000,000 elements.
 *
 * For every size and case it records comparisons and average time per search.
 * It also measures the cost of sorting and estimates how many searches are needed
 * for sorting first (to use binary search) to pay off.
 */
public class Benchmark {

    public static final int[] SIZES = {100, 1_000, 10_000, 100_000, 1_000_000};
    public static final String[] CASES = {"First", "Last", "Middle", "Missing", "Average"};

    private static final int RANDOM_TARGETS = 1000;            // targets for the "Average" case
    private static final long MIN_MEASURE_NANOS = 30_000_000L; // 30 ms per measurement
    private static final long WARMUP_NANOS = 10_000_000L;      // 10 ms of warm-up
    private static final int SORT_RUNS = 5;
    private static final int MEASURE_REPEATS = 3;              // the median is reported

    private static volatile long sink; // keeps the JIT from removing the measured searches

    /** Plain search operation (no counters) used to measure time. */
    private interface Op {
        int apply(int[] array, int target);
    }

    /** One row of results: a size and a case. */
    private static class Row {
        int n;
        String caseName;
        double comparisonsLinear;
        double comparisonsBinary;
        double nsLinear;
        double nsBinary;
    }

    /** Per-size summary: sorting cost and break-even point. */
    private static class Summary {
        int n;
        double sortMs;
        double nsLinearAvg;
        double nsBinaryAvg;
        double breakEvenSearches; // -1 if binary search is not faster
    }

    public static void run() throws IOException {

        LinearSearch linear = new LinearSearch();
        BinarySearch binary = new BinarySearch();

        System.out.println("Warming up the JVM...");
        warmUp(linear, binary);

        List<Row> rows = new ArrayList<>();
        List<Summary> summaries = new ArrayList<>();

        for (int n : SIZES) {

            System.out.println("Processing n = " + format(n) + " ...");

            int[] unsorted = DatasetGenerator.generateUnsorted(n);

            // Preparation cost (sorting a copy)
            double sortMs = measureSortMs(unsorted);
            int[] sorted = unsorted.clone();
            Arrays.sort(sorted);

            int[][] targets = {
                    {unsorted[0]},
                    {unsorted[n - 1]},
                    {unsorted[n / 2]},
                    {DatasetGenerator.missingTarget(n)},
                    DatasetGenerator.randomExistingTargets(unsorted, RANDOM_TARGETS)
            };

            double nsLinearAvg = 0;
            double nsBinaryAvg = 0;

            for (int c = 0; c < CASES.length; c++) {

                Row row = new Row();
                row.n = n;
                row.caseName = CASES[c];

                // Comparisons (average over the targets of the case)
                long totalLinear = 0;
                long totalBinary = 0;
                for (int target : targets[c]) {
                    totalLinear += linear.searchCounting(unsorted, target).comparisons;
                    totalBinary += binary.searchCounting(sorted, target).comparisons;
                }
                row.comparisonsLinear = (double) totalLinear / targets[c].length;
                row.comparisonsBinary = (double) totalBinary / targets[c].length;

                // Times (ns per search)
                row.nsLinear = measure(linear::search, unsorted, targets[c]);
                row.nsBinary = measure(binary::search, sorted, targets[c]);

                rows.add(row);

                if (c == CASES.length - 1) {
                    nsLinearAvg = row.nsLinear;
                    nsBinaryAvg = row.nsBinary;
                }
            }

            Summary summary = new Summary();
            summary.n = n;
            summary.sortMs = sortMs;
            summary.nsLinearAvg = nsLinearAvg;
            summary.nsBinaryAvg = nsBinaryAvg;
            double gainPerSearchNs = nsLinearAvg - nsBinaryAvg;
            summary.breakEvenSearches = gainPerSearchNs > 0
                    ? (sortMs * 1_000_000.0) / gainPerSearchNs
                    : -1;
            summaries.add(summary);
        }

        printConsole(rows, summaries);
        saveFiles(rows, summaries);
    }

    // ------------------------------------------------------------------
    // Measurements
    // ------------------------------------------------------------------

    private static void warmUp(LinearSearch linear, BinarySearch binary) {
        int[] unsorted = DatasetGenerator.generateUnsorted(10_000);
        int[] sorted = unsorted.clone();
        Arrays.sort(sorted);
        int[] targets = DatasetGenerator.randomExistingTargets(unsorted, 200);
        for (int i = 0; i < 3; i++) {
            measure(linear::search, unsorted, targets);
            measure(binary::search, sorted, targets);
        }
        // Warm up sorting too, so its measurement does not include JIT compilation
        int[] big = DatasetGenerator.generateUnsorted(200_000);
        for (int i = 0; i < 8; i++) {
            int[] copy = big.clone();
            Arrays.sort(copy);
            sink = copy[0];
        }
    }

    /**
     * Average time (ns) per search (median of 3 repetitions). Repeats the batch of targets
     * until enough time has accumulated for a stable measurement. A single target is
     * replicated so that the cost of nanoTime is not measured on every call.
     */
    private static double measure(Op op, int[] data, int[] targets) {

        int[] batch = targets;
        if (targets.length == 1) {
            batch = new int[1000];
            Arrays.fill(batch, targets[0]);
        }

        long acc = 0;

        // Warm-up
        long warmStart = System.nanoTime();
        do {
            for (int t : batch) {
                acc += op.apply(data, t);
            }
        } while (System.nanoTime() - warmStart < WARMUP_NANOS);

        // Measurement: median of several repetitions to reduce noise
        double[] samples = new double[MEASURE_REPEATS];
        for (int rep = 0; rep < MEASURE_REPEATS; rep++) {
            long calls = 0;
            long start = System.nanoTime();
            long elapsed;
            do {
                for (int t : batch) {
                    acc += op.apply(data, t);
                }
                calls += batch.length;
                elapsed = System.nanoTime() - start;
            } while (elapsed < MIN_MEASURE_NANOS);
            samples[rep] = (double) elapsed / calls;
        }

        sink = acc;
        Arrays.sort(samples);
        return samples[MEASURE_REPEATS / 2];
    }

    /** Median (ms) of several Arrays.sort runs on copies of the array. */
    private static double measureSortMs(int[] unsorted) {

        double[] times = new double[SORT_RUNS];
        for (int r = 0; r < SORT_RUNS; r++) {
            int[] copy = unsorted.clone();
            long start = System.nanoTime();
            Arrays.sort(copy);
            times[r] = (System.nanoTime() - start) / 1_000_000.0;
            sink = copy[0];
        }
        Arrays.sort(times);
        return times[SORT_RUNS / 2];
    }

    // ------------------------------------------------------------------
    // Output
    // ------------------------------------------------------------------

    private static void printConsole(List<Row> rows, List<Summary> summaries) {

        System.out.println();
        System.out.println("=== RESULTS: comparisons and time per search ===");
        System.out.println("Linear on UNSORTED data | Binary on SORTED data");
        System.out.println("First/Last/Middle = position of the target in the unsorted array.");
        System.out.println("Average = " + RANDOM_TARGETS + " random targets that do exist.");

        int currentN = -1;
        for (Row r : rows) {
            if (r.n != currentN) {
                currentN = r.n;
                System.out.println();
                System.out.println("n = " + format(r.n));
                System.out.printf(Locale.US, "  %-10s %14s %14s %14s %14s%n",
                        "Case", "Linear comp.", "Binary comp.", "Linear (ns)", "Binary (ns)");
            }
            System.out.printf(Locale.US, "  %-10s %14s %14s %14s %14s%n",
                    r.caseName,
                    number(r.comparisonsLinear),
                    number(r.comparisonsBinary),
                    number(r.nsLinear),
                    number(r.nsBinary));
        }

        System.out.println();
        System.out.println("=== SORTING COST AND BREAK-EVEN POINT (average case) ===");
        System.out.printf(Locale.US, "%12s %12s %14s %14s %20s%n",
                "n", "Sort (ms)", "Linear (ns)", "Binary (ns)", "Searches to break even");
        for (Summary s : summaries) {
            System.out.printf(Locale.US, "%12s %12s %14s %14s %20s%n",
                    format(s.n),
                    millis(s.sortMs),
                    number(s.nsLinearAvg),
                    number(s.nsBinaryAvg),
                    breakEvenText(s));
        }
    }

    private static void saveFiles(List<Row> rows, List<Summary> summaries) throws IOException {

        Path dir = Paths.get("results");
        Files.createDirectories(dir);

        // Detailed CSV
        StringBuilder csv = new StringBuilder();
        csv.append("n,case,comparisons_linear,comparisons_binary,ns_linear,ns_binary\n");
        for (Row r : rows) {
            csv.append(String.format(Locale.US, "%d,%s,%.2f,%.2f,%.2f,%.2f%n",
                    r.n, r.caseName, r.comparisonsLinear, r.comparisonsBinary, r.nsLinear, r.nsBinary));
        }
        Files.write(dir.resolve("results.csv"), csv.toString().getBytes(StandardCharsets.UTF_8));

        // Summary CSV
        StringBuilder csv2 = new StringBuilder();
        csv2.append("n,sort_ms,ns_linear_avg,ns_binary_avg,searches_to_break_even\n");
        for (Summary s : summaries) {
            csv2.append(String.format(Locale.US, "%d,%.3f,%.2f,%.2f,%s%n",
                    s.n, s.sortMs, s.nsLinearAvg, s.nsBinaryAvg,
                    s.breakEvenSearches < 0 ? "never" : String.format(Locale.US, "%.0f", s.breakEvenSearches)));
        }
        Files.write(dir.resolve("sorting_summary.csv"), csv2.toString().getBytes(StandardCharsets.UTF_8));

        // Markdown tables (to paste into the report)
        StringBuilder md = new StringBuilder();
        md.append("# Search benchmark results\n\n");
        md.append("Linear search runs on unsorted data; binary search runs on sorted data. ");
        md.append("First / Last / Middle refer to the position of the target in the unsorted array; ");
        md.append("Average uses ").append(RANDOM_TARGETS).append(" random targets that exist.\n");
        md.append("Times depend on the machine; comparison counts do not.\n\n");

        for (int n : SIZES) {
            md.append("## n = ").append(format(n)).append("\n\n");
            md.append("| Case | Linear comparisons | Binary comparisons | Linear time (ns) | Binary time (ns) |\n");
            md.append("|---|---:|---:|---:|---:|\n");
            for (Row r : rows) {
                if (r.n == n) {
                    md.append("| ").append(r.caseName)
                            .append(" | ").append(number(r.comparisonsLinear))
                            .append(" | ").append(number(r.comparisonsBinary))
                            .append(" | ").append(number(r.nsLinear))
                            .append(" | ").append(number(r.nsBinary))
                            .append(" |\n");
                }
            }
            md.append("\n");
        }

        md.append("## Sorting cost and break-even point (average case)\n\n");
        md.append("| n | Sort (ms) | Linear time (ns) | Binary time (ns) | Searches to break even |\n");
        md.append("|---:|---:|---:|---:|---:|\n");
        for (Summary s : summaries) {
            md.append("| ").append(format(s.n))
                    .append(" | ").append(millis(s.sortMs))
                    .append(" | ").append(number(s.nsLinearAvg))
                    .append(" | ").append(number(s.nsBinaryAvg))
                    .append(" | ").append(breakEvenText(s))
                    .append(" |\n");
        }
        Files.write(dir.resolve("results.md"), md.toString().getBytes(StandardCharsets.UTF_8));

        System.out.println();
        System.out.println("Files written to the 'results/' folder: "
                + "results.csv, sorting_summary.csv, results.md");
    }

    private static String breakEvenText(Summary s) {
        return s.breakEvenSearches < 0 ? "never" : format(Math.max(1, Math.round(s.breakEvenSearches)));
    }

    /**
     * Number with thousands separators and up to 2 decimals.
     * Whole values are shown without decimals (e.g. 1, 1,000 or 5.71).
     */
    private static String number(double value) {
        if (Math.abs(value - Math.rint(value)) < 0.005 || value >= 1000) {
            return format(Math.round(value));
        }
        return String.format(Locale.US, "%.2f", value);
    }

    /** Milliseconds with 3 decimals (small sorts take only microseconds). */
    private static String millis(double ms) {
        return String.format(Locale.US, "%.3f", ms);
    }

    private static String format(long value) {
        return String.format(Locale.US, "%,d", value);
    }
}
