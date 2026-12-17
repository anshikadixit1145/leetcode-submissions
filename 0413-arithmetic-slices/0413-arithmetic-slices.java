class Solution {
    public int numberOfArithmeticSlices(int[] arr) {
        int totalSlices = 0;
        int streak = 0;
        
        for (int idx = 2; idx < arr.length; idx++) {
            int diff1 = arr[idx] - arr[idx - 1];
            int diff2 = arr[idx - 1] - arr[idx - 2];
            
            if (diff1 == diff2) {
                streak++;
                totalSlices += streak;
            } else {
                streak = 0;
            }
        }
        return totalSlices;
    }
}
