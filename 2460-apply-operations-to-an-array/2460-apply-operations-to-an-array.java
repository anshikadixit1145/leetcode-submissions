class Solution {
    public int[] applyOperations(int[] nums) {
        int n = nums.length;

        // Step 1: Apply the adjacent equality operation
        for (int i = 0; i < n - 1; i++) {
            if (nums[i] == nums[i + 1]) {
                nums[i] *= 2;
                nums[i + 1] = 0;
            }
        }

        // Step 2: Shift all non-zero elements to the front
        int writeIdx = 0;
        for (int i = 0; i < n; i++) {
            if (nums[i] != 0) {
                int temp = nums[writeIdx];
                nums[writeIdx] = nums[i];
                nums[i] = temp;
                writeIdx++;
            }
        }

        return nums;
    }
}
