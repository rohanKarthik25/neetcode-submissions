class Solution {
    int[] nums;
    List<List<Integer>> res;
    public List<List<Integer>> subsets(int[] nums) {
        this.nums = nums;
        res = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        backtrack(0,current);
        return res;
    }
    public void backtrack(int idx,List<Integer> current){
        if(idx == nums.length){
            res.add(new ArrayList(current));
            return;
        }
        current.add(nums[idx]);
        backtrack(idx+1,current);
        current.remove(current.size()-1);
        backtrack(idx+1,current);
    }
}
