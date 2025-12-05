// 104743
public class Jones7 {
    public static void main(String[] args) {
        int result = solve();
        System.out.println(result);
    }

    private static int solve() {
        int count = 0;
        int num = 1;

        while (count < 10001) {
            num++;
            if (isPrime(num)) {
                count++;
            }
        }

        return num; // the 10001st prime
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