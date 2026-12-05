class Solution {
    public int maxArea(int[] heights) {
            int n = heights.length;
            int right = n-1;
            int left = 0;
            int maxArea = 0;
            while(left<right){
                int width = right-left;
                int currentHeight = Math.min(heights[left],heights[right]);
                int currentArea = currentHeight*width;
                maxArea = Math.max(maxArea,currentArea);
                if(heights[right]>heights[left]){
                    left++;
                }
                else if(heights[left]>heights[right]){
                    right--;
                }
                else{
                left++;
                right--;}
            }
    return maxArea;
    }
}
