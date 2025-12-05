// 232792560
public class Jones5 {
    public static void main(String[] args) {
        long result = solve();
        System.out.println(result);
    }

    private static long solve() {
        long lcm = 1;
        for (int i = 1; i <= 20; i++) {
            lcm = lcm(lcm, i);
        }
        return lcm;
    }

    private static long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    private static long lcm(long a, long b) {
        return a / gcd(a, b) * b;
    }
}