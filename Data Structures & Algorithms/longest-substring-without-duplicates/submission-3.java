class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> set = new HashSet<>();
        int maxLength = 0;
        int left = 0, right = 0;
        while (right < s.length()) {
            while (right < s.length() && !set.contains(s.charAt(right))) {
                set.add(s.charAt(right++));
            }
            // System.out.println("Current right: " + right);
            // System.out.println("Current left: " + left);
            maxLength = Math.max(maxLength, right - left);
            // System.out.println("Max Length = " + maxLength);
            if (right == s.length()) {
                break;
            }
            while (set.contains(s.charAt(right))) {
                set.remove(s.charAt(left++));
            }
        }
        return maxLength;
    }
}
