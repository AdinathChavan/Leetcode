class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        
        List<List<Integer>> list = new ArrayList<>();
        int i=0;

        while(i<intervals.length && intervals[i][1]<newInterval[0]){
            list.add(List.of(intervals[i][0],intervals[i][1]));
            i++;
        }

        while(i<intervals.length && intervals[i][0]<=newInterval[1]){
            newInterval[0]= Math.min(intervals[i][0],newInterval[0]);
            newInterval[1]= Math.max(intervals[i][1],newInterval[1]);
            i++;
        }
        list.add(List.of(newInterval[0],newInterval[1]));

        while(i<intervals.length){
            list.add(List.of(intervals[i][0],intervals[i][1]));
            i++;
        }

        int[][] arr = new int[list.size()][2];

        for(int j=0; j<list.size(); j++){
            arr[j][0]=list.get(j).get(0);
            arr[j][1]=list.get(j).get(1);
        }

        return arr;
    }
}