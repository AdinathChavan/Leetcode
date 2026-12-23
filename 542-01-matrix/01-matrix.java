class Solution {

    class Pair{
        int row;
        int col;
        int step;

        Pair(int a, int b, int c){
            this.row = a;
            this.col = b;
            this.step = c;
        }
    }
    public int[][] updateMatrix(int[][] mat) {

        int r = mat.length;
        int c = mat[0].length;

        boolean[][] visited = new boolean[r][c];
        int[][] result = new int[r][c];
        Queue<Pair> que = new LinkedList<>();
        int[][] trav = { {+1,0},{-1,0},{0,+1},{0,-1}};

        for(int i=0; i<r; i++){
            for(int j=0; j<c; j++){
                if(mat[i][j]==0){
                    que.offer(new Pair(i,j,0));
                    visited[i][j]=true;
                }
            }
        }

        while(!que.isEmpty()){
            Pair p = que.poll();
            int row = p.row;
            int col = p.col;
            int steps = p.step;

            result[row][col]=steps;

            for(int[] e : trav){
                int newRow = row+e[0];
                int newCol = col+e[1];

                if(newRow>=0 && newRow<r && newCol>=0 && newCol<c && !visited[newRow][newCol]){
                        visited[newRow][newCol]=true;
                        que.offer(new Pair(newRow,newCol,steps+1));
                }

            }

        }


        return result;
    }
}