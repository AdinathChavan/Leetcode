class Solution {
    public int findTheCity(int n, int[][] edges, int distanceThreshold) {
        
        int row = edges.length;
        int col = edges[0].length;

        int[][] mat = new int[n][n];

        for(int i=0; i<n; i++){
            Arrays.fill(mat[i],Integer.MAX_VALUE);
        }

        for(int i=0; i<edges.length; i++){
            int u = edges[i][0];
            int v = edges[i][1];
            int wt = edges[i][2];

            mat[u][v]=wt;
            mat[v][u]=wt;
        }

        for(int i=0; i<n; i++) mat[i][i]=0;

        for(int k=0; k<n; k++){
            for(int i=0; i<n; i++){
                for(int j=0; j<n; j++){
                    if(mat[k][j]==Integer.MAX_VALUE || mat[i][k]==Integer.MAX_VALUE) continue;
                    mat[i][j]= Math.min( mat[i][j], mat[i][k]+mat[k][j]);
                }
            }
        }

        List<List<Integer>> list = new ArrayList<>();

        for(int i=0; i<n; i++) list.add(new ArrayList<>());

        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                if(mat[i][j]<=distanceThreshold){
                    list.get(i).add(j);
                }
            }
        }

        int maxCity = Integer.MAX_VALUE;
        int max = Integer.MAX_VALUE;

        for(int i=0; i<list.size(); i++){
            int size = list.get(i).size();

            if(size==max){
                maxCity = Math.max(maxCity,i);
            }
            else if(size<max){
                max=size;
                maxCity = i;
            }
        }

        return maxCity;
    }
}