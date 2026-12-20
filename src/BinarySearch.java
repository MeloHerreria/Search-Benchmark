/**
 * Iterative linear (sequential) search.
 * Precondition: none (works on sorted or unsorted data).
 * Complexity: best case O(1), average O(n), worst case O(n).
 */
public class LinearSearch {

    /** Plain version (no counters). Used to measure running time. */
    public int search(int[] array, int target) {

        for (int i = 0; i < array.length; i++) {

            if (array[i] == target) {
                return i;
            }
        }

        return -1;
    }

    /**
     * Same logic, but counts comparisons.
     * Criterion: 1 comparison for every element checked against the target.
     */
    public SearchResult searchCounting(int[] array, int target) {

        long comparisons = 0;

        for (int i = 0; i < array.length; i++) {

            comparisons++;
            if (array[i] == target) {
                return new SearchResult(i, comparisons);
            }
        }

        return new SearchResult(-1, comparisons);
    }
}
