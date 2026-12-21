import java.io.IOException;
import java.util.Arrays;
import java.util.Scanner;

/**
 * Lab 09 - Search Benchmark.
 *
 * Usage:
 *   java Main              -> interactive menu
 *   java Main demo         -> demo with the small array (search challenge)
 *   java Main tests        -> correctness and edge-case tests
 *   java Main benchmark    -> full benchmark (100 ... 1,000,000 elements)
 */
public class Main {

    public static void main(String[] args) throws IOException {

        if (args.length > 0) {
            execute(args[0].toLowerCase(), null);
            return;
        }

        Scanner scanner = new Scanner(System.in);

        System.out.println("--");
        System.out.println("     LAB 09: SEARCH BENCHMARK");
        System.out.println("--");
        System.out.println("1. Demo: search challenge (10-element array)");
        System.out.println("2. Correctness and edge-case tests");
        System.out.println("3. Full benchmark (100 to 1,000,000 elements)");
        System.out.print("Choose an option: ");

        int option = scanner.hasNextInt() ? scanner.nextInt() : 0;
        switch (option) {
            case 1:
                execute("demo", scanner);
                break;
            case 2:
                execute("tests", scanner);
                break;
            case 3:
                execute("benchmark", scanner);
                break;
            default:
                System.out.println("Invalid option.");
        }

        scanner.close();
    }

    private static void execute(String mode, Scanner scanner) throws IOException {
        switch (mode) {
            case "demo":
                demo(scanner != null ? scanner : new Scanner(System.in));
                break;
            case "tests":
                boolean ok = SearchTests.run();
                if (!ok) {
                    System.exit(1);
                }
                break;
            case "benchmark":
                Benchmark.run();
                break;
            default:
                System.out.println("Unknown mode: " + mode + " (use demo, tests or benchmark)");
        }
    }

    /** Original search challenge: small array and a target typed by the user. */
    private static void demo(Scanner scanner) {

        int[] unsortedArray = {
                45, 12, 78, 3, 56,
                89, 21, 10, 67, 34
        };

        LinearSearch linear = new LinearSearch();
        BinarySearch binary = new BinarySearch();

        System.out.println("--");
        System.out.println("     SEARCH CHALLENGE");
        System.out.println("--");

        System.out.println("\nOriginal array:");
        System.out.println(Arrays.toString(unsortedArray));

        System.out.print("\nEnter the number you want to search for: ");
        int target = scanner.nextInt();

        // Linear search
        System.out.println("\n--- LINEAR SEARCH ---");

        SearchResult linearResult = linear.searchCounting(unsortedArray, target);

        System.out.println("Algorithm: Linear search");
        System.out.println("Precondition: No sorting needed");
        System.out.println("Complexity: O(n)");
        System.out.println("Preparation cost: None");
        printResult(linearResult);

        // Binary search
        int[] sortedArray = unsortedArray.clone();
        Arrays.sort(sortedArray);

        System.out.println("\n--- BINARY SEARCH ---");

        System.out.println("Sorted array:");
        System.out.println(Arrays.toString(sortedArray));

        SearchResult binaryResult = binary.searchCounting(sortedArray, target);

        System.out.println("Algorithm: Binary search");
        System.out.println("Precondition: Sorted array");
        System.out.println("Complexity: O(log n)");
        System.out.println("Preparation cost: O(n log n)");
        printResult(binaryResult);
    }

    private static void printResult(SearchResult result) {
        if (result.found()) {
            System.out.println("Result: Element found");
            System.out.println("Position: " + result.index);
        } else {
            System.out.println("Result: Element not found");
        }
        System.out.println("Comparisons: " + result.comparisons);
    }
}
