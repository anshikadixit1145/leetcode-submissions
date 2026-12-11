
class Solution {
    public boolean canMakeSubsequence(String str1, String str2) {
        int i = 0;
        int n = str2.length();

        for (int j = 0; j < str1.length() && i < n; j++) {
            char c1 = str1.charAt(j);
            char c2 = str2.charAt(i);

            // Check if c1 matches c2 directly OR after one cyclic increment
            if (c1 == c2 || (c1 - 'a' + 1) % 26 == (c2 - 'a')) {
                i++;
            }
        }

        return i == n;
    }
}
