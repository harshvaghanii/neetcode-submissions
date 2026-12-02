class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        util(res, nums, 0, new ArrayList<>());
        return res;
    }

    public void util(List<List<Integer>> res, int[] nums, int index, List<Integer> curr_list) {
        if (index == nums.length) {
            res.add(new ArrayList<>(curr_list));
            return;
        }
        util(res, nums, index + 1, curr_list);
        curr_list.add(nums[index]);
        util(res, nums, index + 1, curr_list);
        curr_list.remove(curr_list.size() - 1);
    }

}