class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        

        int[][] dist = new int[n+1][n+1];
        int minDist = Integer.MIN_VALUE;

        for(int i=1; i<=n; i++){
            Arrays.fill(dist[i],Integer.MAX_VALUE);
            dist[i][i]=0;
        }

        for(int i=0; i<times.length; i++){
            int u = times[i][0];
            int v = times[i][1];
            int wt = times[i][2];
            dist[u][v]=wt;
        }

        for(int s=1; s<=n; s++){
            for(int i=1; i<=n; i++){
                for(int j=1; j<=n; j++){
                    if(dist[i][s]==Integer.MAX_VALUE || dist[s][j]==Integer.MAX_VALUE) continue;
                    dist[i][j]= Math.min(dist[i][j], dist[i][s]+dist[s][j]);
                }
            }
        }

        for(int i=1; i<=n; i++){
            if(i==k) continue;
            if(dist[k][i]==Integer.MAX_VALUE) return -1;
            else minDist = Math.max(minDist, dist[k][i]);
        }

        return minDist;

        

    }
}