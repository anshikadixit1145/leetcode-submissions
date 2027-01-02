class Solution {
    public int numDifferentIntegers(String word) {
        Set<String> seen = new HashSet<>();
        int n = word.length(), i = 0;
        while (i < n) {
            if (!Character.isDigit(word.charAt(i))) { i++; continue; }
            while (i < n && word.charAt(i) == '0') i++;
            int start = i;
            while (i < n && Character.isDigit(word.charAt(i))) i++;
            seen.add(word.substring(start, i));
        }
        return seen.size();
    }
}
