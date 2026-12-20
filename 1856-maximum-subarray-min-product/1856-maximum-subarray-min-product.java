import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int maxSumMinProduct(int[] nums) {
        int n = nums.length;
        long[] prefixSum = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefixSum[i + 1] = prefixSum[i] + nums[i];
        }

        long maxProduct = 0;
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() && (i == n || nums[stack.peek()] >= nums[i])) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                int right = i;

                // Sum of subarray from (left + 1) to (right - 1)
                long subarraySum = prefixSum[right] - prefixSum[left + 1];
                maxProduct = Math.max(maxProduct, nums[mid] * subarraySum);
            }
            stack.push(i);
        }
        return (int) (maxProduct % 1_000_000_007);
    }
}
