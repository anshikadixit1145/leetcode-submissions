import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        // Store each value and its current index for O(1) lookups
        Map<Integer, Integer> numToIndex = new HashMap<>(nums.length);
        for (int i = 0; i < nums.length; i++) {
            numToIndex.put(nums[i], i);
        }

        // Apply each replacement operation
        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];

            // Retrieve the index of the value to replace and update the array
            int index = numToIndex.get(oldVal);
            nums[index] = newVal;

            // Update the map with the new value's position and remove the old one
            numToIndex.put(newVal, index);
            numToIndex.remove(oldVal);
        }

        return nums;
    }
}
