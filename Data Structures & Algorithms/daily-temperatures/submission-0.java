class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer> res = new Stack<>();
        int n = temperatures.length;
        res.push(0);
        int result[] = new int[n];
        for(int i = 0;i<n;i++){
            int c = 0;
            boolean hasWarm = false;
            for(int j = i+1;j<n;j++){
                c++;
                if(temperatures[j]>temperatures[i]){
                    hasWarm = true;
                    break;
                }
            }
            result[i] = c;
            if(hasWarm == false){
                c = 0;
                result[i] = c;
            }
        }
        return result;
    }
}
