class Solution {
    public int findClosestNumber(int[] nums) {
     int nearest=Integer.MAX_VALUE;
     int output=0;
     for(int i=0; i<nums.length; i++){
           int distance=Math.abs(nums[i]-0);

            if(distance<nearest){
               nearest=distance;
               output=nums[i];
            }else if(distance == nearest){
                if(nums[i]>output){
                    output=nums[i];
                }
            }
            
     }  
     return output;

    }
}