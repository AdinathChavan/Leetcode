class Solution {
    public int coinChange(int[] coins, int amount) {
        
        int[][] dp = new int[coins.length][amount+1];

        int ans = find(0,coins,amount,dp);

        if(ans>=1e9){
            return -1;
        }
        return ans;

    }

    public int find(int i, int[] coins, int amount, int[][] dp){

        if(i==coins.length-1){
            if(amount%coins[i]==0){
                return amount/coins[i];
            }
            return (int) 1e9;
        }

        if(dp[i][amount]!=0) return dp[i][amount];

        int take = Integer.MAX_VALUE;

        if(coins[i]<=amount){
            take = 1+ find(i,coins,amount-coins[i],dp);
        }
        int notTake = find(i+1,coins,amount,dp);

        return dp[i][amount]= Math.min(take,notTake);
    }
}