class Solution {
    public boolean isBipartite(int[][] graph) {

        int[] visited = new int[graph.length];

        for(int i=0; i<graph.length; i++){
            if(visited[i]==0){
                if(!dfs(i,1,visited,graph)) return false;
            }
        }

        return true;
        
    }

    public boolean dfs(int node , int color, int[] visited, int[][] graph){
        visited[node]=color;

        for(int e:graph[node]){
            if(visited[e]==0){
                if(!dfs(e,-color,visited,graph)) return false;
            }
            else if(visited[e]==color){
                return false;
            }
        }

        return true;
    }
}