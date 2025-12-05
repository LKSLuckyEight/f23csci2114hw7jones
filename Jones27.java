// -59231
public class Jones27 {
    public static void main(String[] args) {
        int result = solve();
        System.out.println(result);
    }

    private static int solve() {
        int bestA = 0;
        int bestB = 0;
        int bestLen = 0;

        for (int a = -999; a <= 999; a++) {
            for (int b = -1000; b <= 1000; b++) {
                int n = 0;
                while (true) {
                    int value = n * n + a * n + b;
                    if (!isPrime(value)) {
                        break;
                    }
                    n++;
                }
                if (n > bestLen) {
                    bestLen = n;
                    bestA = a;
                    bestB = b;
                }
            }
        }

        return bestA * bestB;
    }

    private static boolean isPrime(int n) {
        if (n < 2) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;

        int limit = (int) Math.sqrt(n);
        for (int i = 3; i <= limit; i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }
}