class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        
     
        boolean[] visited = new boolean[numCourses];
        boolean[] dfsVisited = new boolean[numCourses];

        List<List<Integer>> adj = new ArrayList<>();

        for(int i=0; i<numCourses; i++) adj.add(new ArrayList<>());

        for(int[] pre : prerequisites){
            adj.get(pre[1]).add(pre[0]);
        }

        for(int i=0; i<numCourses; i++){
            if(!visited[i]){
                if(dfs(i,visited,dfsVisited,adj)) return false;
            }
        } 

        return true;

    }

    public boolean dfs(int node , boolean[] visited, boolean[] dfsVisited, List<List<Integer>> adj){

        visited[node]=true;
        dfsVisited[node]=true;

        for(int i : adj.get(node)){
            if(!visited[i]){
                 if(dfs(i,visited,dfsVisited,adj)) return true;
            }
            else if(dfsVisited[i]){
                return true;
            }
        }

        dfsVisited[node]=false;
        return false;
    }
}