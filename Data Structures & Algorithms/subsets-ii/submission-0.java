class Solution {
    int[] nums;
    List<List<Integer>> res = new ArrayList<>();

    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        this.nums = nums;
        List<Integer> current = new ArrayList<>();
        backtrack(0,current);
        return res;
    }

    private void backtrack(int idx, List<Integer> current) {
        res.add(new ArrayList<>(current));

        for (int i = idx; i < nums.length; i++) {
            if (i > idx && nums[i] == nums[i - 1]) {
                continue;
            }
            current.add(nums[i]);
            backtrack(i + 1, current);
            current.remove(current.size() - 1);
        }
    }
}