class Solution {
    public boolean canJump(int[] nums) {
        
        Boolean[] dp = new Boolean[nums.length];

        return jump(0,nums,dp);
    }

    public boolean jump(int i, int[] nums, Boolean[] dp){

        if(i==nums.length-1) return true;
        if(dp[i]!=null) return dp[i];

        boolean result = false;
        for(int j=i+1; j<=i+nums[i]; j++){
            result = result || jump(j,nums,dp);
        }
        return dp[i]=result;
    }
}