class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        left[1] = 2;
        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
        }

        right[n - 1] = 1;
        right[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
        }

        int ans = 0;
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, left[i]);
        }

        for (int p = 0; p < n; p++) {
            if (p >= 1) {
                ans = Math.max(ans, left[p - 1] + 1);
            }
            if (p <= n - 2) {
                ans = Math.max(ans, right[p + 1] + 1);
            }

            if (p >= 1 && p <= n - 2) {
                int a = nums[p - 1];
                int c = nums[p + 1];

                if (left[p - 1] >= 2) {
                    int d = a - nums[p - 2];
                    if (c - a == 2 * d) {
                        ans = Math.max(ans, left[p - 1] + 2);
                        if (right[p + 1] >= 2 && nums[p + 2] - c == d) {
                            ans = Math.max(ans, left[p - 1] + 1 + right[p + 1]);
                        }
                    }
                }

                if (right[p + 1] >= 2) {
                    int d = nums[p + 2] - c;
                    if (c - a == 2 * d) {
                        ans = Math.max(ans, right[p + 1] + 2);
                    }
                }
            }
        }

        return ans;
    }
}