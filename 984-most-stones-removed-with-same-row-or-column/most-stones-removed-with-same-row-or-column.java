class Solution {

    public class DisjointSet{
        int[] parent , size;

        DisjointSet(int n){
            parent = new int[n];
            size = new int[n];

            for(int i=0; i<n; i++){
                parent[i]=i;
                size[i]=1;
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

            if(size[pu]>size[pv]){
                parent[pv]=pu;
                size[pu]= size[pu]+size[pv];
            }
            else{
                parent[pu]=pv;
                size[pv]= size[pu]+size[pv];
            }
        }
    }

    public int removeStones(int[][] stones) {
        
        int maxRow =0;
        int maxCol = 0;

        for(int i=0; i<stones.length; i++){
            maxRow = Math.max(stones[i][0],maxRow);
            maxCol = Math.max(stones[i][1],maxCol);
        }

        int components = 0;

        DisjointSet set = new DisjointSet(maxRow+maxCol+2);
        Map<Integer,Integer> map = new HashMap<>();

        for(int i=0; i<stones.length; i++){
            int r = stones[i][0];
            int c = stones[i][1];
            int nc = maxRow+c+1;
            set.unionBySize(r,nc);
            map.put(r,1);
            map.put(nc,1);
        }

        for(Map.Entry<Integer,Integer> it : map.entrySet()){
            if(set.findParent(it.getKey())==it.getKey()){
                components++;
            }
        }

        return stones.length-components;
    
    }
}