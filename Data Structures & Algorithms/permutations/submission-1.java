class Solution {
    int[] nums;
    List<List<Integer>> res = new ArrayList<>();
    public List<List<Integer>> permute(int[] nums) {
        this.nums = nums;
        List<Integer> current = new ArrayList<>();
        backtrack(0,current);
        return res;
    }
    public void backtrack(int idx,List<Integer> current){
        if(current.size() == nums.length){
            res.add(new ArrayList(current));
            return;
        }
        for(int num : nums){
            if(current.contains(num)){
                continue;
            }
            current.add(num);
            backtrack(idx+1,current);
            current.remove(current.size()-1);
        }
    }
}
