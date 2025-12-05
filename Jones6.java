// 25164150
public class Jones6 {
    public static void main(String[] args) {
        long result = solve();
        System.out.println(result);
    }

    private static long solve() {
        int n = 100;

        long sum = n * (n + 1L) / 2;
        long sumOfSquares = n * (n + 1L) * (2L * n + 1) / 6;

        long squareOfSum = sum * sum;

        return squareOfSum - sumOfSquares;
    }
}