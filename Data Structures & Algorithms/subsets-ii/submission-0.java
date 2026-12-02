class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        util(res, list, 0, nums);
        return res;
    }

    public void util(List<List<Integer>> res, List<Integer> list, int index, int[] nums) {
        if (index == nums.length) {
            res.add(new ArrayList<>(list));
            return;
        }
        list.add(nums[index]);
        util(res, list, index + 1, nums);
        list.remove(list.size() - 1);
        while (index + 1 < nums.length) {
            if (nums[index] == nums[index + 1])
                index += 1;
            else
                break;
        }
        util(res, list, index + 1, nums);
    }

}