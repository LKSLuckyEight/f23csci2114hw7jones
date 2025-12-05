// 1366
import java.math.BigInteger;

public class Jones16 {
    public static void main(String[] args) {
        int result = solve();
        System.out.println(result);
    }

    private static int solve() {
        BigInteger n = BigInteger.valueOf(2).pow(1000);
        String s = n.toString();
        int sum = 0;

        for (int i = 0; i < s.length(); i++) {
            sum += s.charAt(i) - '0';
        }

        return sum;
    }
}