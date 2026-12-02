class Solution {
    public int lengthOfLongestSubstring(String s) {
        if (s.length() < 2)
            return s.length();
        int i = 0;
        int j = i + 1;

        Set<Character> set = new HashSet<>();
        set.add(s.charAt(i));

        int curr_length = 1;
        int max_length = 1;

        while (j < s.length()) {
            while (j < s.length() && !set.contains(s.charAt(j))) {
                set.add(s.charAt(j));
                j += 1;
            }
            curr_length = j - i;
            max_length = Math.max(max_length, curr_length);

            if (j == s.length())
                break;

            while (i < j && set.contains(s.charAt(j))) {
                set.remove(s.charAt(i));
                i += 1;
            }

        }

        return max_length;

    }
}