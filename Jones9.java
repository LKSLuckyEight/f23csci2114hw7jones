// 31875000
public class Jones9 {
    public static void main(String[] args) {
        int result = solve();
        System.out.println(result);
    }

    private static int solve() {
        for (int a = 1; a < 1000; a++) {
            for (int b = a + 1; b < 1000; b++) {
                int c = 1000 - a - b;
                if (c > b && a * a + b * b == c * c) {
                    return a * b * c;
                }
            }
        }
        return -1; // should never reach here
    }
}