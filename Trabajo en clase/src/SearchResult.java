/**
 * Result of a search: the position found (-1 if the target does not exist)
 * and the number of comparisons made against the target.
 */
public class SearchResult {

    public final int index;
    public final long comparisons;

    public SearchResult(int index, long comparisons) {
        this.index = index;
        this.comparisons = comparisons;
    }

    public boolean found() {
        return index != -1;
    }
}
