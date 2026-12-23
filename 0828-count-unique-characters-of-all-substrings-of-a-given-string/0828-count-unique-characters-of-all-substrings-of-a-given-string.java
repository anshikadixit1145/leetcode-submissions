import java.util.ArrayList;
import java.util.List;

class Solution {
    public int uniqueLetterString(String s) {
        int n = s.length();
        // Store all indices for each character ('A' to 'Z')
        List<Integer>[] indices = new ArrayList[26];
        for (int i = 0; i < 26; i++) {
            indices[i] = new ArrayList<>();
            indices[i].add(-1); // Virtual left boundary
        }

        for (int i = 0; i < n; i++) {
            indices[s.charAt(i) - 'A'].add(i);
        }

        int totalUnique = 0;
        for (int i = 0; i < 26; i++) {
            indices[i].add(n); // Virtual right boundary
            List<Integer> list = indices[i];
            
            // Calculate contribution for each occurrence
            for (int j = 1; j < list.size() - 1; j++) {
                int leftChoices = list.get(j) - list.get(j - 1);
                int rightChoices = list.get(j + 1) - list.get(j);
                totalUnique += leftChoices * rightChoices;
            }
        }

        return totalUnique;
    }
}
