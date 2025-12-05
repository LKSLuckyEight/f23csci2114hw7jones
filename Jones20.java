// 648
import java.math.BigInteger;

public class Jones20 {
    public static void main(String[] args) {
        int result = solve();
        System.out.println(result);
    }

    private static int solve() {
        BigInteger fact = BigInteger.ONE;

        // compute 100!
        for (int i = 2; i <= 100; i++) {
            fact = fact.multiply(BigInteger.valueOf(i));
        }

        // convert to string and sum digits
        String s = fact.toString();
        int sum = 0;

        for (int i = 0; i < s.length(); i++) {
            sum += s.charAt(i) - '0';
        }

        return sum;
    }
}