class Solution {

    class Pair{
        int row;
        int col;

        Pair(int a, int b){
            this.row=a;
            this.col=b;
        }
    }
    public void solve(char[][] board) {

        int r = board.length;
        int c = board[0].length;

        boolean[][] visited = new boolean[r][c];
        Queue<Pair> que = new LinkedList<>();
        int[][] trav = {{+1,0},{-1,0},{0,+1},{0,-1}};

        for(int i=0; i<r; i++){
            if(board[i][0]=='O'){
                que.offer(new Pair(i,0));
                visited[i][0]=true;
            }
        }
        for(int i=0; i<r; i++){
            if(board[i][c-1]=='O'){
                que.offer(new Pair(i,c-1));
                visited[i][c-1]=true;
            }
        }
        for(int i=0; i<c; i++){
            if(board[0][i]=='O'){
                que.offer(new Pair(0,i));
                visited[0][i]=true;
            }
        }
        for(int i=0; i<c; i++){
            if(board[r-1][i]=='O'){
                que.offer(new Pair(r-1,i));
                visited[r-1][i]=true;
            }
        }

        while(!que.isEmpty()){
            Pair p = que.poll();
            int row = p.row;
            int col = p.col;

            for(int[] e : trav){
                int nrow = row+e[0];
                int ncol = col+e[1];

                if(nrow>=1 && nrow<r-1 && ncol>=1 && ncol<c-1 && !visited[nrow][ncol]){
                    if(board[nrow][ncol]=='O'){
                        visited[nrow][ncol]=true;
                        que.offer(new Pair(nrow,ncol));
                    }
                }
            }


        }

        for(int i=1; i<r-1; i++){
            for(int j=1; j<c-1; j++){
                if(!visited[i][j] && board[i][j]=='O'){
                    board[i][j]='X';
                }
            }
        }
        
    }
}