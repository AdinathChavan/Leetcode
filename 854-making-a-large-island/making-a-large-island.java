class Solution {

    public class DisjointSet{
        int[] parent;
        int[] size;

        DisjointSet(int n){
            parent = new int[n];
            size = new int[n];

            for(int i=0; i<n; i++){
                parent[i]=i;
                size[i]=1;
            }
        }

        public void print(){
            for(int i=0; i<this.size.length; i++){
                System.out.print(parent[i]+" ");
            }
        }

        public int findParent(int node){
            if(node == parent[node]) return node;
            return parent[node]=findParent(parent[node]);
        }

        public void unionBySize(int u, int v){
            int pu = findParent(u);
            int pv = findParent(v);
            
            if(pu==pv) return;

            if(size[pu]<size[pv]){
                parent[pu]=pv;
                size[pv] = size[pu]+size[pv];
            }
            else{
                parent[pv]=pu;
                size[pu] = size[pu]+size[pv];
            }
        }

        public int getSize(int node ){
            return this.size[this.parent[node]];
        }
    }


    public int largestIsland(int[][] grid) {

        int row = grid.length; 
        int col = grid[0].length;
        int max = Integer.MIN_VALUE;

        boolean[][] visited = new boolean[row][col];

        int[][] trav = {{+1,0},{-1,0},{0,+1},{0,-1}};

        int n = row*col;

        DisjointSet set = new DisjointSet(n);

        for(int i=0; i<row; i++){
            for(int j=0; j<col; j++){
                if(grid[i][j]==1 && !visited[i][j]){

                    int num = (i*row)+j;

                    for(int[] e : trav){
                        int nr = i+e[0];
                        int nc = j+e[1];

                        if(nr<0 || nr>=row || nc<0 || nc>=col || grid[nr][nc]==0) continue; 

                        int t = (nr*row)+nc;

                        set.unionBySize(num,t);

                    }

                }
            }
        }

        for(int i=0; i<row; i++){
            for(int j=0; j<col; j++){
                if(grid[i][j]==0){
                    Set<Integer> hash = new HashSet<>();
                    for(int[]  e: trav){
                        int nr = i+e[0];
                        int nc = j+e[1];

                        if(nr<0 || nr>=row || nc<0 || nc>=col || grid[nr][nc]==0) continue;

                        int num = (nr*row)+nc;
                        if(hash.contains(set.findParent(num))) continue;
                        hash.add(set.findParent(num));
                    }
                    int size = 0;
                    for(Integer e : hash){
                        size+= set.size[e];
                    }
                    max = Math.max(max, size+1);
                }
            }
        }
        
        return max==Integer.MIN_VALUE?n:max;
        
    }
}