class Solution {
    List<List<Integer>> res = new ArrayList<>();
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<Integer> values = new ArrayList<>();
        Arrays.sort(candidates);
        backtrack(candidates,target,values,0);
        return res;
    }
    public void backtrack(int[] candidates, int target, List<Integer> values, int i){
        if(target == 0){
            res.add(new ArrayList(values));
            return;
        }
        if(target < 0 || i>= candidates.length){
            return;
        }
        values.add(candidates[i]);
        backtrack(candidates,target-candidates[i],values,i+1);
        values.remove(values.size()-1);
        int next = i+1;
        while(next<candidates.length && candidates[i] == candidates[next]){
            next++ ;
        }
        backtrack(candidates,target,values,next);
    }
}
