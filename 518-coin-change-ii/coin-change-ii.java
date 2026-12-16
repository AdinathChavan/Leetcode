class Solution {
    public int change(int amount, int[] coins) {

        Integer[][] dp = new Integer[coins.length][amount+1];
        return find(0,amount,0,coins,dp);
    }

    public int find(int i, int amount, int sum, int[] coins, Integer[][] dp){

        if(sum==amount){
            return 1;
        }
        if(i>=coins.length){
            return 0;
        }

        if(dp[i][sum]!=null) return dp[i][sum];

        int take =0;

        if(sum+coins[i]<=amount){
            take = find(i, amount, sum+coins[i], coins, dp);
        }

        int notTake = find(i+1, amount,sum, coins, dp);

        return  dp[i][sum]=take+notTake;
    }
}