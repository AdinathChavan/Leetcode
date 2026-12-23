class Solution {

    class Pair{
        int row;
        int col;
        int steps;
        
        Pair(int a, int b, int c){
            this.row = a;
            this.col = b;
            this.steps = c;
        }

    }
    public int[][] highestPeak(int[][] isWater) {

        int r = isWater.length;
        int c = isWater[0].length;

        Queue<Pair> que = new LinkedList<>();
        int[][] result = new int[r][c];
        boolean[][] visited = new boolean[r][c];  
        int[][] trav = {{+1,0},{-1,0},{0,+1},{0,-1}};

        for(int i=0; i<r; i++){
            for(int j=0; j<c; j++){
                if(isWater[i][j]==1){
                    que.offer(new Pair(i,j,0));
                    visited[i][j]=true;
                }
            }
        }

        while(!que.isEmpty()){
            Pair p = que.poll();
            int row = p.row;
            int col = p.col;
            int steps = p.steps;

            result[row][col]=steps;

            for(int[] e : trav){
                int nrow = row+e[0];
                int ncol = col+e[1];

                if(nrow>=0 && nrow<r && ncol>=0 && ncol<c && !visited[nrow][ncol]){
                    que.offer(new Pair(nrow, ncol, steps+1));
                    visited[nrow][ncol]=true;
                }
            }
        }

        return result;   
    }
}