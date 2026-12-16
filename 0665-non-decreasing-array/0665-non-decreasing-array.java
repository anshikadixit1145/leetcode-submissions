class Solution {
    public boolean checkPossibility(int[] nums) {
        boolean modified = false;

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] < nums[i - 1]) {
                if (modified) {
                    return false;
                }
                modified = true;

                // Lower the previous peak if possible; otherwise raise the current valley
                if (i == 1 || nums[i - 2] <= nums[i]) {
                    nums[i - 1] = nums[i];
                } else {
                    nums[i] = nums[i - 1];
                }
            }
        }

        return true;
    }
}
