/**
 * Iterative binary search.
 * Precondition: the array must be sorted in ascending order by the same key.
 * Complexity: best case O(1), average O(log n), worst case O(log n).
 */
public class BinarySearch {

    /** Plain version (no counters). Used to measure running time. */
    public int search(int[] array, int target) {

        int left = 0;
        int right = array.length - 1;

        while (left <= right) {

            // Avoids the overflow that (left + right) can cause with very large arrays
            int middle = left + (right - left) / 2;

            if (array[middle] == target) {
                return middle;
            }

            if (array[middle] < target) {
                left = middle + 1;
            } else {
                right = middle - 1;
            }
        }

        return -1;
    }

    /**
     * Same logic, but counts comparisons.
     * Criterion: 1 comparison per iteration (the middle element against the target,
     * treated as a three-way comparison: less, equal or greater).
     * With n = 1,000,000 this gives about 20 comparisons, as the theory predicts.
     */
    public SearchResult searchCounting(int[] array, int target) {

        int left = 0;
        int right = array.length - 1;
        long comparisons = 0;

        while (left <= right) {

            int middle = left + (right - left) / 2;

            comparisons++;
            if (array[middle] == target) {
                return new SearchResult(middle, comparisons);
            }

            if (array[middle] < target) {
                left = middle + 1;
            } else {
                right = middle - 1;
            }
        }

        return new SearchResult(-1, comparisons);
    }
}
