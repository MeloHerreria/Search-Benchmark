import java.util.Random;

/**
 * Generates reproducible datasets (fixed seed) for the benchmark.
 * Values are the even numbers 0, 2, 4, ..., 2(n-1), shuffled at random.
 * This way odd numbers NEVER exist and can be used as missing targets.
 */
public class DatasetGenerator {

    public static final long SEED = 42L;

    /** Unsorted array of n distinct elements (Fisher-Yates shuffle). */
    public static int[] generateUnsorted(int n) {

        int[] data = new int[n];
        for (int i = 0; i < n; i++) {
            data[i] = 2 * i;
        }

        Random random = new Random(SEED + n);
        for (int i = n - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            int tmp = data[i];
            data[i] = data[j];
            data[j] = tmp;
        }

        return data;
    }

    /** Target that does not exist in the dataset (odd, inside the value range). */
    public static int missingTarget(int n) {
        return 2 * (n / 2) + 1;
    }

    /** k targets that do exist, picked at random from the dataset. */
    public static int[] randomExistingTargets(int[] data, int k) {

        Random random = new Random(SEED * 31 + data.length);
        int[] targets = new int[k];
        for (int i = 0; i < k; i++) {
            targets[i] = data[random.nextInt(data.length)];
        }
        return targets;
    }
}
