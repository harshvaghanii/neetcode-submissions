class Solution {
    public boolean canPermutePalindrome(String s) {
        Map<Character, Integer> map = new HashMap<>();
        for(char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        boolean foundOddLength = false;
        for(int freq: map.values()) {
            if(freq % 2 == 0) continue;
            if(foundOddLength) return false;
            foundOddLength = true;
        }
        return true;
    }
}