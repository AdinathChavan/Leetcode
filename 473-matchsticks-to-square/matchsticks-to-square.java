class Solution {
    public boolean makesquare(int[] matchsticks) {
        
        int sum =0; 
        int[] bucket = new int[4];
        for(int i=0; i<matchsticks.length; i++){
            sum+=matchsticks[i];
        }
        Arrays.sort(matchsticks);

        if(sum%4!=0) return false;

        return find(0,matchsticks,bucket,sum/4);
    }

    public boolean find(int i, int[] nums, int[] bucket, int target){

        if(i==nums.length) return true;

        for(int j=0; j<4; j++){
            if(bucket[j]+nums[i]<=target){
                bucket[j]+=nums[i];

                if(find(i+1,nums,bucket,target)){
                    return true;
                }

                bucket[j]-=nums[i];
            }

            if(bucket[j]==0){
                break;
            }
        }

        return false;
    }
}