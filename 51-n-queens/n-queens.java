class Solution {
    public List<List<String>> solveNQueens(int n) {
        
        int[] leftRow = new int[n];
        int[] lower = new int[2*n-1];
        int[] upper = new int[2*n-1];


        List<StringBuffer> board = new ArrayList<>();
        List<List<String>> ans = new ArrayList<>();
        List<String> queen = new ArrayList<>();
        String s = "";

        for(int i=0; i<n; i++){
            s+=".";
        }

        for(int i=0; i<n; i++){
            board.add(new StringBuffer(s));
        }

      findPlaces(0,n, lower, upper, leftRow, ans, board );
      return ans;
    }

    public void findPlaces(int col, int n, int[] lower, int[] upper, int[] leftRow, List<List<String>> ans, List<StringBuffer> board){

        if(col==n){
           List<String> list = new ArrayList<>();
           for(StringBuffer e : board){
            list.add(e.toString());
           }
           ans.add(new ArrayList<>(list));
           return;
        }

        for(int row=0; row<n; row++){

            if(leftRow[row]==0 && lower[row+col]==0 && upper[(n-1)+(row-col)]==0){
                board.get(row).setCharAt(col,'Q');
                leftRow[row]=1;
                lower[row+col]=1;
                upper[n-1+row-col]=1;
                findPlaces(col+1, n, lower, upper, leftRow, ans, board);
                board.get(row).setCharAt(col,'.');
                leftRow[row]=0;
                lower[row+col]=0;
                upper[n-1+row-col]=0;
            }
        }
    }
}