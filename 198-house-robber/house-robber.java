class Solution {
    public int rob(int[] nums) {
        int[] dp = new int[nums.length];
        Arrays.fill(dp,-1);
        return find(0, nums, dp);
    }

    public int find(int i, int[] nums, int[] dp){

        if(i==nums.length-1) return nums[i];
        if(i>nums.length-1) return 0;
        if(dp[i]!=-1) return dp[i];

        int pick = find(i+2, nums, dp) + nums[i];
        int notPick = find(i+1, nums, dp);

        return dp[i]=Math.max(pick, notPick);
    }
}