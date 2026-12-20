class Solution {
    public boolean canPartitionKSubsets(int[] nums, int k) {
        
        int[] bucket = new int[k];
        List<List<Integer>> list = new ArrayList<>();
        for(int i=0; i<k; i++){
            list.add(new ArrayList<>());
        }

        Arrays.sort(nums);
        int sum =0; 
        for(int i=0; i<nums.length; i++){
            sum+=nums[i];
        }

        if(sum%k!=0) return false;

        boolean result = solve(nums.length-1,sum/k,nums,bucket,list);
        System.out.println(list);
        return result;

    }

    public boolean solve(int i, int target, int[] nums, int[] bucket, List<List<Integer>> list ){

        if(i==-1) {
            return true;
        }

        for(int j=0; j<bucket.length; j++){
            if(bucket[j]+nums[i]<=target){
                bucket[j]+=nums[i];
                list.get(j).add(nums[i]);
                if(solve(i-1,target,nums,bucket,list)){
                    return true;
                }
                bucket[j]-=nums[i];
                list.get(j).removeLast();
            }
            if(bucket[j]==0){
                break;
            }
        }
        return false;
    }
}