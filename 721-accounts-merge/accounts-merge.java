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

        public int findParent(int u){
            if(u==parent[u]){
                return u;
            }
            return parent[u]=findParent(parent[u]);
        }

        public void union(int u, int v){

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
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        
        Map<String, Integer> map = new HashMap<>();
        List<List<String>> ans = new ArrayList<>();

        int n = accounts.size();

        DisjointSet set = new DisjointSet(n);

        for(int i=0; i<n; i++){
           for(int j=1; j<accounts.get(i).size(); j++){
             
                String s = accounts.get(i).get(j);

                if(map.containsKey(s)){
                   set.union(map.get(s),i);
                }
                else{
                    map.put(s,i);
                }
           }
        }

        ArrayList<String>[] list = new ArrayList[n];

        for(int i=0; i<n; i++){
            list[i]= new ArrayList();
        }

        for(Map.Entry<String,Integer> e : map.entrySet()){
             String mail = e.getKey();
             int node = set.findParent(e.getValue());
             list[node].add(mail);
        }

        for(int i=0; i<n; i++){
            if(list[i].size()==0) continue;
            List<String> temp = new ArrayList<>();
            Collections.sort(list[i]);
            temp.add(accounts.get(i).get(0));

            for(String s : list[i]){
                temp.add(s);
            }
            ans.add(temp);
        }

        return ans;

        

        
    
        
    }
}