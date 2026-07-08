class Solution {
    public String longestPalindrome(String s) {
        String res = "";
        for (int i = 0; i < s.length(); i++) {
            String odd = PalindromeExpansion(s, i, i); // center on one char: "aba"
            String even = PalindromeExpansion(s, i, i + 1); // center between two: "abba"
            if (odd.length() > res.length())
                res = odd;
            if (even.length() > res.length())
                res = even;
        }

        return res;
    }

    private String PalindromeExpansion(String s, int left, int right) {

        while (left >= 0 && right <= s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;

        }
        return s.substring(left + 1, right);
    }
}