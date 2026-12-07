class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int n = matrix.length;
        for(int i=0;i<n;i++){
            int left = 0;
            int right = matrix[0].length-1;
            while(left<=right){
                int mid = (left+right)/2;
                if(matrix[i][mid] == target){
                    return true;
                }
                else if(matrix[i][mid] < target){
                    left++;
                }
                else if(matrix[i][mid] > target){
                    right--;
                }
            }
        }
        return false;
    }
}
