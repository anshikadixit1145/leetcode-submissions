class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long totalSum = 0;
        
        // Calculate the total sum using long to prevent integer overflow
        for (int num : nums) {
            totalSum += num;
        }
        
        long leftSum = 0;
        long minDiff = Long.MAX_VALUE;
        int minIndex = 0;
        
        for (int i = 0; i < n; i++) {
            leftSum += nums[i];
            long rightSum = totalSum - leftSum;
            
            // Calculate left average (first i + 1 elements)
            long leftAvg = leftSum / (i + 1);
            
            // Calculate right average (last n - i - 1 elements; 0 if no elements remain)
            long rightAvg = (i == n - 1) ? 0 : rightSum / (n - i - 1);
            
            long diff = Math.abs(leftAvg - rightAvg);
            
            // Update minimum difference and index (strictly '<' ensures we keep the smallest index)
            if (diff < minDiff) {
                minDiff = diff;
                minIndex = i;
            }
        }
        
        return minIndex;
    }
}
