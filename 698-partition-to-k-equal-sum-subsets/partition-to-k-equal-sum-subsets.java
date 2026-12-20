class Solution {
    public boolean canPartitionKSubsets(int[] nums, int k) {
        
        int[] bucket = new int[k];

        Arrays.sort(nums);
        int sum =0; 
        for(int i=0; i<nums.length; i++){
            sum+=nums[i];
        }

        if(sum%k!=0) return false;

        return solve(nums.length-1,sum/k,nums,bucket);
    }

    public boolean solve(int i, int target, int[] nums, int[] bucket){

        if(i==-1) return true;

        for(int j=0; j<bucket.length; j++){
            if(bucket[j]+nums[i]<=target){
                bucket[j]+=nums[i];

                if(solve(i-1,target,nums,bucket)){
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