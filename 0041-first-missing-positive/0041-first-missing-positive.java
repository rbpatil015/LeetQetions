class Solution {
    public int firstMissingPositive(int[] nums) {
        Set<Integer>s=new LinkedHashSet<>();
        int max=0;
        for(int i=0; i<nums.length; i++){
            max=Math.max(max,nums[i]);
            s.add(nums[i]);
        }

        for(int i=1; i<=max; i++){
            if(!s.contains(i)){
                return i;
            }
        }

        return max+1;   
     }
}