class Solution {
    public int thirdMax(int[] nums) {
        long top1 = Long.MIN_VALUE, top2 = Long.MIN_VALUE, top3 = Long.MIN_VALUE;
        for (int val : nums) {
            if (val == top1 || val == top2 || val == top3) continue;
            if (val > top1) { top3 = top2; top2 = top1; top1 = val; }
            else if (val > top2) { top3 = top2; top2 = val; }
            else if (val > top3) { top3 = val; }
        }
        return (int) (top3 == Long.MIN_VALUE ? top1 : top3);
    }
}
