class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        List<Integer> ans = new ArrayList<>();
        Boolean[] dp = new Boolean[graph.length];
        boolean[] visited = new boolean[graph.length];
        for(int i=0; i<graph.length;  i++){
            if(dfs(i,graph,ans,visited,dp)){
                ans.add(i);
            }
        }
        return ans;
    }

    public boolean dfs(int i, int[][] graph, List<Integer> ans, boolean[] visited, Boolean[] dp){

        if(graph[i].length==0) return true;
        if(visited[i]) return false;
        if(dp[i]!=null) return dp[i];

        visited[i]=true;
        boolean check = true;
        for(int j=0; j<graph[i].length; j++){
            check = check && dfs(graph[i][j],graph,ans,visited,dp);
        }
        visited[i]=false;
        return  dp[i]=check;
    }
}