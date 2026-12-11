class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        // a = max prefix of s matched in t with 0 replacements
        // b = max prefix of s matched in t with at most 1 replacement
        int a = 0;
        int b = 0;

        for (int j = 0; j < t.length(); j++) {
            char ch = t.charAt(j);

            // Transition for b (at most 1 replacement):
            // 1. Continue matching normally without replacing at this step
            int nextB = b;
            if (b < n && ch == s.charAt(b)) {
                nextB = b + 1;
            }
            // 2. Use the 1 allowed replacement here to match s[a] with ch
            if (a < n) {
                nextB = Math.max(nextB, a + 1);
            }

            // Transition for a (0 replacements):
            int nextA = a;
            if (a < n && ch == s.charAt(a)) {
                nextA = a + 1;
            }

            a = nextA;
            b = nextB;

            if (b == n) {
                return true;
            }
        }

        return b == n;
    }
}
