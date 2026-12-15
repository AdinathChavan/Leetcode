class Solution {
    int count=0;
    public int totalNQueens(int n) {
    
        int[] lower = new int[2*n-1];
        int[] upper = new int[2*n-1];
        int[] leftRow = new int[n];

        List<StringBuffer> board = new ArrayList<>();
        String s = "";

        for(int i=0; i<n; i++){
            s+=".";
        }
        for(int i=0; i<n; i++){
            board.add(new StringBuffer(s));
        }

        find(0,n,leftRow,lower,upper, board);

        return this.count;
    }   

    public void find(int col, int n, int[] leftRow, int[] lower, int[] upper, List<StringBuffer> board){

        if(col==n){
            count++;
            return;
        }

        for(int row=0; row<n; row++){

            if(leftRow[row]==0 && lower[row+col]==0 && upper[n-1+row-col]==0){
                board.get(row).setCharAt(col,'Q');
                leftRow[row]=1;
                lower[row+col]=1;
                upper[n-1+row-col]=1;
                find(col+1,n,leftRow,lower,upper,board);
                board.get(row).setCharAt(col,'.');
                leftRow[row]=0;
                lower[row+col]=0;
                upper[n-1+row-col]=0;
            }
        }
    }
}