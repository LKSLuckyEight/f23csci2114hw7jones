// 142913828922
public class Jones10 {
    public static void main(String[] args) {
        long result = solve();
        System.out.println(result);
    }

    private static long solve() {
        int limit = 2_000_000;
        boolean[] composite = new boolean[limit];
        long sum = 0;

        for (int i = 2; i < limit; i++) {
            if (!composite[i]) {
                sum += i;

                // Mark multiples as composite
                for (long j = (long) i * i; j < limit; j += i) {
                    composite[(int) j] = true;
                }
            }
        }

        return sum;
    }
}