class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int p[] = new int[n];
        int s[] = new int[n];
        int a[] = new int[n];
        p[0] = nums[0];
        s[n-1] = nums[n-1];
        int prefix = 1;
        for(int i = 0;i<n;i++){
            a[i] = prefix;
            prefix = prefix * nums[i];
        }
        int suffix = 1; 
        for(int i = n-1;i>=0;i--){
            a[i] *= suffix;
            suffix = suffix * nums[i];
        }
        return a;
    }
}  
