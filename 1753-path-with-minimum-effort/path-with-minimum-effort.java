class Solution {

    public class Pair{
        int row;
        int col;
        int val;

        Pair(int a, int b, int c){
            this.row = a; 
            this.col = b; 
            this.val = c;
        }
    }

    public int minimumEffortPath(int[][] heights) {

        int row = heights.length; 
        int col = heights[0].length;

        int[][] dist = new int[row][col];
        PriorityQueue<Pair> que = new PriorityQueue<>((x,y)->(x.val-y.val));
        int[][] trav = {{1,0},{-1,0},{0,1},{0,-1}};
        
        for(int i=0; i<row; i++){
            for(int j=0; j<col; j++){
                dist[i][j]=Integer.MAX_VALUE;
            }
        }

        dist[0][0]=0;

        que.offer(new Pair(0,0,0));

        while(!que.isEmpty()){

            Pair p = que.poll();

            if(p.row==row-1 && p.col==col-1) return dist[p.row][p.col];

            for(int[] e: trav){

                int nrow = p.row+e[0];
                int ncol = p.col+e[1];

                if(nrow<0 || ncol<0 || nrow>=row || ncol>=col) continue;

                int newEffort = Math.max(p.val,Math.abs(heights[p.row][p.col]-heights[nrow][ncol]));

                if(newEffort<dist[nrow][ncol]){
                    dist[nrow][ncol]=newEffort;
                    que.offer(new Pair(nrow,ncol,newEffort));
                }
            }


        }

        return 0;
    }
}