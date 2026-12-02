class Solution {
    public int characterReplacement(String s, int k) {
        Map<Character, Integer> map = new HashMap<>();
        int i = 0;
        int j = i;
        if (s.length() == 1)
            return 1;
        int res = 1;
        map.put(s.charAt(i), 1);

        while (i < s.length()) {
            while (j < s.length() && (j - i + 1) - getMaxCount(map) <= k) {
                j += 1;
                res = Math.max(res, j - i);
                if (j == s.length())
                    break;
                map.put(s.charAt(j), map.getOrDefault(s.charAt(j), 0) + 1);
            }
            if (j == s.length())
                break;
            map.put(s.charAt(i), map.get(s.charAt(i)) - 1);
            i += 1;
        }

        return res;

    }

    public int getMaxCount(Map<Character, Integer> map) {
        int res = Integer.MIN_VALUE;
        for (char key : map.keySet()) {
            res = Math.max(res, map.get(key));
        }
        return res;
    }

}