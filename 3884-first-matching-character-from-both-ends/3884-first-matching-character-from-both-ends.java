class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        
        // Iterate up to the middle of the string (inclusive for odd lengths)
        for (int i = 0; i <= n / 2; i++) {
            if (s.charAt(i) == s.charAt(n - i - 1)) {
                return i;
            }
        }
        
        return -1;
    }
}
