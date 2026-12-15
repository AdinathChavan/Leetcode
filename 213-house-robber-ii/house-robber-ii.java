class Solution {
    public int rob(int[] nums) {

        if(nums.length==1) return nums[0];

        List<Integer> list1 = new ArrayList<>();
        List<Integer> list2 = new ArrayList<>();

        for(int i=0; i<nums.length; i++){
            if(i!=0) list1.add(nums[i]);
            if(i!=nums.length-1) list2.add(nums[i]);
        }
        return Math.max(findPath(list1), findPath(list2));
    }

    public int findPath(List<Integer> list){
       
        int prev = list.get(0);
        int prev2 =0;

        for(int i=1; i<list.size(); i++){

            int take = list.get(i);

            if(i>1) take += prev2;

            int notTake = 0 + prev;

            int curi = Math.max(take, notTake);

            prev2 = prev;
            prev = curi;
        }

        return prev;
    }
}