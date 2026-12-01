class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long ab = lcm(a, b);
        long bc = lcm(b, c);
        long ac = lcm(a, c);
        long abc = lcm(ab, c);

        long low = 1;
        long high = 2_000_000_000L; // Problem guarantees answer <= 2 * 10^9

        while (low < high) {
            long mid = low + (high - low) / 2;
            
            // Inclusion-Exclusion Principle to count ugly numbers <= mid
            long count = (mid / a) + (mid / b) + (mid / c)
                       - (mid / ab) - (mid / bc) - (mid / ac)
                       + (mid / abc);

            if (count >= n) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return (int) low;
    }

    private long gcd(long x, long y) {
        return y == 0 ? x : gcd(y, x % y);
    }

    private long lcm(long x, long y) {
        // Divide before multiplying to prevent 64-bit long overflow
        return (x / gcd(x, y)) * y;
    }
}
