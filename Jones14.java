// 837799
public class Jones14 {
    private static final int LIMIT = 1_000_000;
    private static final int[] memo = new int[LIMIT + 1];

    public static void main(String[] args) {
        int result = solve();
        System.out.println(result);
    }

    private static int solve() {
        int bestStart = 1;
        int bestLength = 1;

        for (int i = 1; i < LIMIT; i++) {
            int length = collatzLength(i);
            if (length > bestLength) {
                bestLength = length;
                bestStart = i;
            }
        }

        return bestStart;
    }

    private static int collatzLength(long n) {
        // If within memo range and already computed
        if (n <= LIMIT && memo[(int) n] != 0) {
            return memo[(int) n];
        }

        int length;
        if (n == 1) {
            length = 1;
        } else if ((n & 1) == 0) { // even
            length = 1 + collatzLength(n / 2);
        } else { // odd
            length = 1 + collatzLength(3 * n + 1);
        }

        if (n <= LIMIT) {
            memo[(int) n] = length;
        }

        return length;
    }
}