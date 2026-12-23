import java.util.Arrays;

class Solution {
    public long appealSum(String s) {
        int n = s.length();
        long totalAppeal = 0;
        
        // Stores the last seen index for each character ('a' to 'z')
        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);

        for (int i = 0; i < n; i++) {
            int charIdx = s.charAt(i) - 'a';
            
            // Number of substrings starting after the previous occurrence
            long leftChoices = i - lastSeen[charIdx];
            // Number of substrings ending at or after the current index
            long rightChoices = n - i;
            
            totalAppeal += leftChoices * rightChoices;
            
            // Update the last seen position of the current character
            lastSeen[charIdx] = i;
        }

        return totalAppeal;
    }
}
