class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int m = rooms.size();
        int n = rooms.get(0).size();

        boolean[] map = new boolean[m];

        check(0,rooms,map);

        for(int i=0; i<map.length; i++){
            if(map[i]==false) return false;
        }

        return true;
    }

    public void check(int i, List<List<Integer>> rooms, boolean[] map){

        if(i>=rooms.size()) return;

        map[i]=true;

        List<Integer> list = rooms.get(i);

        for(Integer e : list){
            if(!map[e]){
                check(e,rooms,map);
            }
        }
    }
}