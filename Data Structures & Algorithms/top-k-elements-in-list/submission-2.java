class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int[] res = new int[k];
        Map<Integer, Integer> freq = new HashMap<>();
        for(int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }
        List<Integer>[] bucket = new List[nums.length + 1];
        for (int i = 0; i < bucket.length; i++) bucket[i] = new ArrayList<>();

        for(Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            int key = entry.getKey();
            int value = entry.getValue();
            bucket[value].add(key);
        }
        int index = 0;
        for(int i = bucket.length - 1; i >= 0 && index < k; i--) {
            for(int num : bucket[i]) {
                res[index++] = num;
                if(index == k) return res;
            }
        }
        return res;
    }
}
