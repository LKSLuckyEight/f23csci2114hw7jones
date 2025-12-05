// 76576500
public class Jones12 {
    public static void main(String[] args) {
        long result = solve();
        System.out.println(result);
    }

    private static long solve() {
        long triangle = 0;
        int n = 0;

        while (true) {
            n++;
            triangle += n; // triangle number T_n

            if (countDivisors(triangle) > 500) {
                return triangle;
            }
        }
    }

    private static int countDivisors(long n) {
        int divisors = 1;
        long temp = n;

        // factor out 2s
        int count = 0;
        while (temp % 2 == 0) {
            temp /= 2;
            count++;
        }
        if (count > 0) {
            divisors *= (count + 1);
        }

        // factor out odd primes
        long p = 3;
        while (p * p <= temp) {
            count = 0;
            while (temp % p == 0) {
                temp /= p;
                count++;
            }
            if (count > 0) {
                divisors *= (count + 1);
            }
            p += 2;
        }

        // if leftover > 1, it's a prime factor with exponent 1
        if (temp > 1) {
            divisors *= 2;
        }

        return divisors;
    }
}