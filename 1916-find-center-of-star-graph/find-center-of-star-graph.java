class Solution {
    public int findCenter(int[][] edges) {

        List<List<Integer>> list = new ArrayList<>();

        for(int i=0; i<=edges.length+1; i++){
            list.add(new ArrayList<>());
        }

        for(int e[] : edges){
            int u = e[0];
            int v = e[1];

            list.get(u).add(v);
            list.get(v).add(u);
        }

        int nodes = list.size()-1;

        for(int i=0; i<list.size(); i++){
            if(list.get(i).size()==nodes-1) return i;
        }

        return -1;
        
    }
}