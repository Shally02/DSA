class Solution {
    public int pivotIndex(int[] nums) {
        int n = nums.length;

        int postfixSum =0;
        int leftSum =0;

        for(int i=n-2; i>=0; i--){
            postfixSum += nums[i+1];
        }
        for(int i=0; i<n; i++){
            if(postfixSum == leftSum) return i;
            leftSum += nums[i];
            if(i!=n-1) postfixSum -= nums[i+1];
        }
        return -1;
    }
}