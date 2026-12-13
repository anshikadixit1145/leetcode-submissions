class Solution {
    public String shiftingLetters(String s, int[] shifts) {
        char[] chars = s.toCharArray();
        int totalShift = 0;
        
        // Traverse backwards to accumulate suffix shifts
        for (int i = chars.length - 1; i >= 0; i--) {
            totalShift = (totalShift + shifts[i]) % 26;
            chars[i] = (char) ('a' + (chars[i] - 'a' + totalShift) % 26);
        }
        
        return String.valueOf(chars);
    }
}
