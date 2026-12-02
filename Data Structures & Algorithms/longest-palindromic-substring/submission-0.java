class Solution {
    public String longestPalindrome(String s) {
        int start = 0;
        int end = 0;

        for (int i = 0; i < s.length(); i++) {
            int length1 = helper(s, i, i);
            int length2 = helper(s, i, i + 1);

            int length = Math.max(length1, length2);
            if (length > end - start) {
                start = i - (length - 1) / 2;
                end = i + (length / 2);
            }
        }

        return s.substring(start, end + 1);
    }

    public int helper(String s, int left, int right) {
        if (s == null)
            return 0;
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left -= 1;
            right += 1;
        }
        return right - left - 1;
    }

}