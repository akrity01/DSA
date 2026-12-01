
class Solution {

    public int nthUglyNumber(int n, int a, int b, int c) {

        long low = 1;

        long high = (long) Math.min(a, Math.min(b, c)) * n;

        // Calculate LCMs, capped at high + 1
        long lcmAB = lcmCapped(a, b, high);
        long lcmAC = lcmCapped(a, c, high);
        long lcmBC = lcmCapped(b, c, high);

        long lcmABC = lcmCapped(lcmAB, c, high);

        while (low < high) {

            long mid = low + (high - low) / 2;

            long count = mid / a
                       + mid / b
                       + mid / c
                       - mid / lcmAB
                       - mid / lcmAC
                       - mid / lcmBC
                       + mid / lcmABC;

            if (count >= n) {
                // There are enough ugly numbers.
                // Try finding a smaller answer.
                high = mid;
            } else {
                // Not enough ugly numbers.
                // Search in the right half.
                low = mid + 1;
            }
        }

        return (int) low;
    }

    // Calculates LCM without allowing it to exceed limit.
    private long lcmCapped(long x, long y, long limit) {

        if (x > limit) {
            return limit + 1;
        }

        long gcd = gcd(x, y);

        // Check before multiplication to avoid overflow.
        if (x / gcd > limit / y) {
            return limit + 1;
        }

        return (x / gcd) * y;
    }

    // Euclidean algorithm to calculate GCD.
    private long gcd(long a, long b) {

        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }
}
