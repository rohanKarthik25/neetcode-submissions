class Solution {
    List<List<Integer>> res = new ArrayList<>();

    public List<List<Integer>> combinationSum(int[] nums, int target) {
        backtrack(nums, 0, target, new ArrayList<>());
        return res;
    }

    private void backtrack(int[] nums, int i, int target, List<Integer> val) {
        if (target == 0) {
            res.add(new ArrayList<>(val)); // snapshot copy
            return;
        }
        if (target < 0 || i >= nums.length) {
            return;
        }
        val.add(nums[i]);
        backtrack(nums, i, target - nums[i], val);
        val.remove(val.size() - 1);
        backtrack(nums, i + 1, target, val);
    }
}