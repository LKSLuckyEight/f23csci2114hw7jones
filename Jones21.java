// 31626
public class Jones21 {
    public static void main(String[] args) {
        int result = solve();
        System.out.println(result);
    }

    private static int solve() {
        int limit = 10000;
        int sum = 0;

        for (int a = 1; a < limit; a++) {
            int b = sumOfProperDivisors(a);

            if (b != a && b < limit && b > 0) {
                if (sumOfProperDivisors(b) == a) {
                    sum += a;
                }
            }
        }

        return sum;
    }

    private static int sumOfProperDivisors(int n) {
        if (n == 1) return 0;

        int sum = 1; // 1 is always a proper divisor for n > 1
        int limit = (int) Math.sqrt(n);

        for (int i = 2; i <= limit; i++) {
            if (n % i == 0) {
                int other = n / i;
                sum += i;
                if (other != i) {
                    sum += other;
                }
            }
        }

        return sum;
    }
}