class Solution {

    public class DisjointSet{
        List<Integer> size = new ArrayList<>();
        List<Integer> parent = new ArrayList<>();

        DisjointSet(int n){
            for(int i=0; i<n; i++){
                size.add(1);
                parent.add(i);
            }
        }

        public int findParent(int node){
            if(node == parent.get(node)){
                return node;
            }

            int p = findParent(parent.get(node));
            parent.set(node, p);
            return parent.get(node);
        }

        public void unionBySize(int u, int v){
            int pu = findParent(u);
            int pv = findParent(v);

            if(pu==pv) return;

            int su = size.get(pu);
            int sv = size.get(pv);

            
            if(su>sv){
                parent.set(pv,pu);
                size.set(pu,sv+su);
            }
            else{
                parent.set(pu,pv);
                size.set(pv,sv+su); 
            }
            
        }
    }
    public int makeConnected(int n, int[][] connections) {
        

        DisjointSet set = new DisjointSet(n);

        int extra = 0;

        for(int[] e : connections){
            int u = e[0];
            int v = e[1];

            if(set.findParent(u)==set.findParent(v)){
                extra++;
            }
            else{
                set.unionBySize(u,v);
            }
        }

        int conC =0;

        for(int i=0; i<n; i++){
            if(set.findParent(i)==i){
                conC++;
            }
        }
        int ans = conC-1;
        if(extra>=ans) return ans;
        return -1;
    }
}