class Solution {
    public String customSortString(String order, String s) {
        // Count frequency of each character in 's'
        int[] freq = new int[26];
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        StringBuilder result = new StringBuilder();

        // Append characters that appear in 'order' first
        for (char c : order.toCharArray()) {
            while (freq[c - 'a'] > 0) {
                result.append(c);
                freq[c - 'a']--;
            }
        }

        // Append remaining characters not present in 'order'
        for (int i = 0; i < 26; i++) {
            while (freq[i] > 0) {
                result.append((char) (i + 'a'));
                freq[i]--;
            }
        }

        return result.toString();
    }
}
