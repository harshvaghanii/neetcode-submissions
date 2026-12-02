class Solution {
    public boolean canPermutePalindrome(String s) {
        Map<Character, Integer> map = new HashMap<>();
        for(char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        boolean isOddLength = s.length() % 2 != 0;
        boolean foundSingleCharacter = false;
        for(int freq: map.values()) {
            if(freq % 2 == 0) continue;
            if(!isOddLength || foundSingleCharacter) return false;
            foundSingleCharacter = true;
        }
        return true;
    }
}