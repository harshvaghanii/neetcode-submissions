class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        util(nums, target, list, res, 0);
        return res;
    }

    private void util(
        int[] nums, int target, List<Integer> list, List<List<Integer>> res, int index) {
        if (target == 0) {
            res.add(new ArrayList<>(list));
            return;
        }
        if (index == nums.length || target < 0) {
            return;
        }
        list.add(nums[index]);
        util(nums, target - nums[index], list, res, index);
        list.remove(list.size() - 1);
        util(nums, target, list, res, index + 1);
    }
}
