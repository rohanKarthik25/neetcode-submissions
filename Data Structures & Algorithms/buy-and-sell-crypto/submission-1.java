class Solution {
    public int maxProfit(int[] prices) {
        int left = 0;
        int best = 0;
       for (int right = 1; right < prices.length; right++){
            if(prices[right]<prices[left]){
                left = right;
            }
            best = Math.max(best,prices[right]-prices[left]);
        } 
        return best;
    }
}
