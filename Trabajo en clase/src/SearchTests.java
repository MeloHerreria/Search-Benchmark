import java.util.Arrays;
import java.util.Random;

/**
 * Correctness and edge-case tests (no external libraries).
 * Covers: empty collection, single element, missing target, duplicates,
 * interval boundaries and a cross-check against random arrays.
 */
public class SearchTests {

    private static int passed;
    private static int failed;

    private static void check(boolean condition, String name) {
        if (condition) {
            passed++;
            System.out.println("  [OK]   " + name);
        } else {
            failed++;
            System.out.println("  [FAIL] " + name);
        }
    }

    /** Runs all tests. Returns true if every test passes. */
    public static boolean run() {

        passed = 0;
        failed = 0;

        LinearSearch lin = new LinearSearch();
        BinarySearch bin = new BinarySearch();

        System.out.println("=== CORRECTNESS AND EDGE-CASE TESTS ===");

        // Empty collection
        int[] empty = {};
        check(lin.search(empty, 5) == -1, "Linear: empty collection returns -1");
        check(bin.search(empty, 5) == -1, "Binary: empty collection returns -1");
        check(bin.searchCounting(empty, 5).comparisons == 0, "Binary: empty collection makes 0 comparisons");

        // Single element
        int[] one = {7};
        check(lin.search(one, 7) == 0 && bin.search(one, 7) == 0, "Single element: target present");
        check(lin.search(one, 3) == -1 && bin.search(one, 3) == -1, "Single element: target absent");

        // Interval boundaries (example from the class slides)
        int[] sorted = {5, 12, 18, 27, 33, 41, 56, 70, 88};
        check(bin.search(sorted, 5) == 0, "Binary: first element (left boundary)");
        check(bin.search(sorted, 88) == 8, "Binary: last element (right boundary)");
        check(bin.search(sorted, 33) == 4, "Binary: middle element");
        check(bin.search(sorted, 41) == 5, "Binary: target 41 from the class example");
        check(lin.search(sorted, 88) == 8, "Linear: last element");

        // Missing target (below, above and between two values)
        check(lin.search(sorted, 1) == -1 && bin.search(sorted, 1) == -1, "Missing target below the minimum");
        check(lin.search(sorted, 100) == -1 && bin.search(sorted, 100) == -1, "Missing target above the maximum");
        check(lin.search(sorted, 30) == -1 && bin.search(sorted, 30) == -1, "Missing target between two values");

        // Duplicates
        int[] dup = {1, 3, 3, 3, 3, 9};
        int idxBin = bin.search(dup, 3);
        check(lin.search(dup, 3) == 1, "Linear with duplicates: returns the first occurrence");
        check(idxBin >= 1 && idxBin <= 4 && dup[idxBin] == 3, "Binary with duplicates: returns a valid position");

        int[] allEqual = {4, 4, 4, 4};
        int idxEq = bin.search(allEqual, 4);
        check(idxEq >= 0 && allEqual[idxEq] == 4, "Binary with all elements equal");

        // Counting versions: comparison bounds
        check(lin.searchCounting(sorted, 5).comparisons == 1, "Linear: best case = 1 comparison");
        check(lin.searchCounting(sorted, 88).comparisons == sorted.length, "Linear: worst case = n comparisons");
        check(lin.searchCounting(sorted, 1).comparisons == sorted.length, "Linear: missing target = n comparisons");

        // Cross-check against many random arrays (with duplicates)
        Random random = new Random(123);
        boolean crossOk = true;
        boolean boundOk = true;
        boolean sameIndexOk = true;
        for (int round = 0; round < 500; round++) {
            int n = random.nextInt(200);
            int[] data = new int[n];
            for (int i = 0; i < n; i++) {
                data[i] = random.nextInt(50);
            }
            int[] sortedData = data.clone();
            Arrays.sort(sortedData);

            for (int target = -1; target <= 51; target++) {
                int a = lin.search(data, target);
                int b = bin.search(sortedData, target);
                boolean existsInData = a != -1;

                if (existsInData != (b != -1)) {
                    crossOk = false;
                }
                if (b != -1 && sortedData[b] != target) {
                    crossOk = false;
                }
                if (a != -1 && data[a] != target) {
                    crossOk = false;
                }

                SearchResult rl = lin.searchCounting(data, target);
                SearchResult rb = bin.searchCounting(sortedData, target);
                if (rl.index != a || rb.index != b) {
                    sameIndexOk = false;
                }
                long maxBinary = 32 - Integer.numberOfLeadingZeros(n); // floor(log2 n) + 1
                if (rb.comparisons > maxBinary) {
                    boundOk = false;
                }
            }
        }
        check(crossOk, "Cross-check: both strategies agree (500 random arrays)");
        check(sameIndexOk, "Counting versions return the same position as the plain ones");
        check(boundOk, "Binary never exceeds floor(log2 n) + 1 comparisons");

        System.out.println();
        System.out.println("Result: " + passed + " tests passed, " + failed + " failed.");
        return failed == 0;
    }

    public static void main(String[] args) {
        System.exit(run() ? 0 : 1);
    }
}
