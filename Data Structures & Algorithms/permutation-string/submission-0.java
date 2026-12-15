class Solution {
    public boolean checkInclusion(String s1, String s2) {
        Map<Character, Integer> map1 = new HashMap<>();
        for (char c : s1.toCharArray()) {
            map1.put(c, map1.getOrDefault(c, 0) + 1);
        }
        int windowSize = s1.length();
        int left = 0, right = windowSize - 1;
        if (s2.length() < s1.length()) {
            return false;
        }
        Map<Character, Integer> map2 = new HashMap<>();
        for (int i = left; i <= right; i++) {
            map2.put(s2.charAt(i), map2.getOrDefault(s2.charAt(i), 0) + 1);
        }
        while (right < s2.length()) {
            if (equalMaps(map1, map2)) {
                return true;
            }
            right++;
            if (right == s2.length()) {
                break;
            }
            map2.put(s2.charAt(right), map2.getOrDefault(s2.charAt(right), 0) + 1);
            map2.put(s2.charAt(left), map2.get(s2.charAt(left)) - 1);
            if (map2.get(s2.charAt(left)) == 0) {
                map2.remove(s2.charAt(left));
            }
            left++;
        }
        return false;
    }

    public boolean equalMaps(Map<Character, Integer> m1, Map<Character, Integer> m2) {
        if (m1.size() != m2.size()) {
            return false;
        }
        for (char c : m1.keySet()) {
            if (!m2.containsKey(c) || m1.get(c) != m2.get(c)) {
                return false;
            }
        }
        return true;
    }
}
