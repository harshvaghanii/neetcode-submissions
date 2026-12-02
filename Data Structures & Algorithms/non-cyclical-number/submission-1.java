class Solution {
    public boolean isHappy(int n) {
        if (n == 1)
            return true;
        Set<Integer> set = new HashSet<>();
        int key = n;

        while (key != 1) {
            set.add(key);
            int value = square(key);
            if (value == 1)
                return true;
            if (set.contains(value))
                return false;
            key = value;
        }
        return false;
    }

    public int square(int n) {
        int res = 0;
        while (n != 0) {
            int digit = n % 10;
            res += digit * digit;
            n /= 10;
        }
        return res;
    }

}
