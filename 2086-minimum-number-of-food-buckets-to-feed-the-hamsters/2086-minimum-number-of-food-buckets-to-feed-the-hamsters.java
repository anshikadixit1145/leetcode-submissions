class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int buckets = 0;

        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) == 'H') {
                // Prioritize placing a bucket to the right (i + 1) to potentially feed a hamster at i + 2
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    buckets++;
                    i += 2; // Skip index i + 1 (bucket) and i + 2 (already fed if it's a hamster)
                } 
                // Otherwise, fall back to placing a bucket to the left (i - 1)
                else if (i > 0 && hamsters.charAt(i - 1) == '.') {
                    buckets++;
                } 
                // No adjacent empty space available
                else {
                    return -1;
                }
            }
        }

        return buckets;
    }
}
