class Solution {
    public int lengthOfLongestSubstring(String s) {

        int left =0;

        Set<Character> set = new HashSet<>();

        int start =0; 
        int max =0;

        while(start<s.length()){
            char c = s.charAt(start);

            while(!s.isEmpty() && set.contains(c)){
                set.remove(s.charAt(left));
                left++;
            }

            set.add(c);
            max = Math.max(max ,start-left+1);
            start++;
        }
        
        return max;
    }
}