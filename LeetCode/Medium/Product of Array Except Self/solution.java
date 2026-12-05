class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];

        int prod = 1;

        for(int i=0; i<n; i++){
            if(i==0) ans[0] = 1;
            else ans[i] = nums[i-1] * ans[i-1]; //left product of each el
        }

        int rightProd = 1;

        for(int i = n-1; i>=0; i--){
            ans[i] *= rightProd;
            rightProd *= nums[i]; //maintaining right product of each el
        }

        return ans;

        
    }
}