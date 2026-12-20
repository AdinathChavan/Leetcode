class Solution {

    class interval{
        int start;
        int end;

        interval(int a, int b){
            this.start = a;
            this.end = b;
        }
    }
    public int eraseOverlapIntervals(int[][] intervals) {
        
       interval[] items = new interval[intervals.length];

       for(int i=0; i<intervals.length; i++){
         items[i]= new interval(intervals[i][0],intervals[i][1]);
       }

       Arrays.sort(items, (a,b)->{
         int r1 = a.end;
         int r2 = b.end;
         return Integer.compare(r1,r2);
       });

       for(interval e: items){
        System.out.print(e.start+" "+e.end+"|");
       }

       int maxTime = items[0].end;
       int count =0;

       for(int i=1; i<items.length; i++){
            if(items[i].start<maxTime){
                count++;
            }else{
                maxTime = items[i].end;
            }
       }
       return count;
    }
}