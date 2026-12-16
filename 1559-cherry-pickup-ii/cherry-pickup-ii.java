class Solution {

    public int cherryPickup(int[][] grid) {
        
        int m = grid.length;
        int n = grid[0].length;
        Integer[][][] dp = new Integer[m+1][n+1][n+1];

        return find(grid, 0, 0, n-1, dp );
   }

   public int find(int[][] grid, int currRow, int col1, int col2, Integer[][][] dp){

      if(currRow==grid.length) return 0;

      if(col1<0 || col2<0 || col1>=grid[0].length || col2>=grid[0].length) return 0;

      if(dp[currRow][col1][col2]!=null) return dp[currRow][col1][col2];

      int result = 0;

      result+= grid[currRow][col1];
      result+= grid[currRow][col2];

      int max = 0;

      for(int x=col1-1; x<=col1+1; x++){
        for(int y=col2-1; y<=col2+1; y++){
            if(x<y){
                max = Math.max(max, find(grid, currRow+1,x,y,dp));
            }
        }
      }

      result+= max;

      return dp[currRow][col1][col2]=result;
   }
}