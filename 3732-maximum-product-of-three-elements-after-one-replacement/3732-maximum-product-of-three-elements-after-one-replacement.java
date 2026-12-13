class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        final long X = 100000L;

        long abs1 = 0, abs2 = 0;
        long max1 = Long.MIN_VALUE, max2 = Long.MIN_VALUE, max3 = Long.MIN_VALUE;
        long min1 = Long.MAX_VALUE, min2 = Long.MAX_VALUE;

        for (int num : nums) {
            long v = num;
            long a = Math.abs(v);

            if (a >= abs1) {
                abs2 = abs1;
                abs1 = a;
            } else if (a > abs2) {
                abs2 = a;
            }

            if (v >= max1) {
                max3 = max2;
                max2 = max1;
                max1 = v;
            } else if (v >= max2) {
                max3 = max2;
                max2 = v;
            } else if (v > max3) {
                max3 = v;
            }

            if (v <= min1) {
                min2 = min1;
                min1 = v;
            } else if (v < min2) {
                min2 = v;
            }
        }

        long best = X * abs1 * abs2;

        if (n >= 4) {
            best = Math.max(best, max1 * max2 * max3);
            best = Math.max(best, max1 * min1 * min2);
        }

        return best;
    }
}