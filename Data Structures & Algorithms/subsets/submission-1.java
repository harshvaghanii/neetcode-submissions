class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        
        util(nums, res, 0, new ArrayList<>());
        
        return res;
    }

    private void util(int[] nums, List<List<Integer>> res, int index, List<Integer> list) {
        if(index == nums.length) {
            res.add(new ArrayList<>(list));
            return;
        }
        util(nums, res, index + 1, list);
        list.add(nums[index]);
        util(nums, res, index + 1, list);
        list.remove(list.size() - 1);
    }

}
