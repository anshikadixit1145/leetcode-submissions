class Solution {
    public int appendCharacters(String s, String t) {
        int i = 0; // Pointer for t
        int n = t.length();

        for (int j = 0; j < s.length() && i < n; j++) {
            if (s.charAt(j) == t.charAt(i)) {
                i++;
            }
        }

        // Remaining characters in t that couldn't be matched in s
        return n - i;
    }
}
