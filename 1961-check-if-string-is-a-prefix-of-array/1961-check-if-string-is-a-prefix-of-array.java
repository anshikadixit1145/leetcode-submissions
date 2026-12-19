class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        
        for (String word : words) {
            sb.append(word);
            
            // Check only when lengths match to avoid unnecessary string allocations
            if (sb.length() == s.length()) {
                return sb.toString().equals(s);
            }
            
            // Early exit if the built prefix is already longer than s
            if (sb.length() > s.length()) {
                return false;
            }
        }
        
        return false;
    }
}
