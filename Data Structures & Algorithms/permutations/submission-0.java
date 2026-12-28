class Solution {
    List<List<Integer>> res = new ArrayList<>();
    int[] nums;
    public List<List<Integer>> permute(int[] nums) {
        this.nums = nums;
        List<Integer> curr = new ArrayList<>();
        backtrack(0,curr);
        return res;
    }
    public void backtrack(int idx,List<Integer> curr){
        if(curr.size() == nums.length){
            res.add(new ArrayList(curr));
            return;
        }
        for(int num:nums){
            if(curr.contains(num)){continue;}
            curr.add(num);
            backtrack(idx+1,curr);
            curr.remove(curr.size()-1);
        }
    }
}
