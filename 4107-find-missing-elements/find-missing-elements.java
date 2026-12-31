class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        
        List<Integer> list = new ArrayList<>();

        Arrays.sort(nums);

        int low = nums[0];
        int high = nums[nums.length-1];

        for(int i=low; i<=high; i++){
            list.add(i);
        }

        for(int i=0; i<nums.length; i++){
            list.remove(list.indexOf(nums[i]));
        }

        return list;

    }
}