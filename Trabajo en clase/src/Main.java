

import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int[] unsortedArray = {
                45, 12, 78, 3, 56,
                89, 21, 10, 67, 34
        };

        LinearSearch linear = new LinearSearch();
        BinarySearch binary = new BinarySearch();

        System.out.println("------------------------------");
        System.out.println("       SEARCH CHALLENGE");
        System.out.println("------------------------------");

        System.out.println("\nOriginal Array:");
        System.out.println(Arrays.toString(unsortedArray));

        System.out.print("\nEnter the number you want to search for: ");
        int target = scanner.nextInt();

        // Linear Search
        System.out.println("\n--- NON-BINARY SEARCH ---");

        int linearResult = linear.search(unsortedArray, target);

        System.out.println("Algorithm: Linear Search");
        System.out.println("Precondition: Sorting is not required");
        System.out.println("Complexity: O(n)");
        System.out.println("Preparation Cost: None");

        if (linearResult != -1) {
            System.out.println("Result: Element found");
            System.out.println("Position: " + linearResult);
        } else {
            System.out.println("Result: Element not found");
        }

        // Binary Search
        int[] sortedArray = unsortedArray.clone();
        Arrays.sort(sortedArray);

        System.out.println("\n--- BINARY SEARCH ---");

        System.out.println("Sorted Array:");
        System.out.println(Arrays.toString(sortedArray));

        int binaryResult = binary.search(sortedArray, target);

        System.out.println("Algorithm: Binary Search");
        System.out.println("Precondition: Array must be sorted");
        System.out.println("Complexity: O(log n)");
        System.out.println("Preparation Cost: O(n log n)");

        if (binaryResult != -1) {
            System.out.println("Result: Element found");
            System.out.println("Position: " + binaryResult);
        } else {
            System.out.println("Result: Element not found");
        }

        scanner.close();
    }
}

