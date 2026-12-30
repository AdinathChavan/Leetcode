class Solution {

    public class Pair{
        int r;
        int c;
        int wt;
    }
    public int swimInWater(int[][] grid) {

        int n = grid.length;
        boolean[][] visited = new boolean[n][n];
        int[][] trav = {{1,0},{-1,0},{0,1},{0,-1}};
        PriorityQueue<int[]> que = new PriorityQueue<>((a,b)->(a[0]-b[0]));
        que.add(new int[]{grid[0][0],0,0});

        int res = 0;

        while(!que.isEmpty()){
            int[] a = que.poll();
            int t = a[0];
            int r = a[1];
            int c = a[2];

            res = Math.max(res,t);

            if(r==n-1 && c==n-1) return res;

            for(int[] e : trav){
                int row = r+e[0];
                int col = c+e[1];

                if(row<0 || row>=n || col<0 || col>=n || visited[row][col]) continue;

                visited[row][col]=true;
                que.add(new int[]{grid[row][col],row,col});

            }

        }

        return res;    
    }
}