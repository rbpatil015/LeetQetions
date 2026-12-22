class Solution {
    public int minSubArrayLen(int target, int[] nums) {
            
            int window=0;
            int minimum=Integer.MAX_VALUE;
            int sum=0;
        for(int i=0; i<nums.length; i++){
            sum+=nums[i];
            window++;

                while(sum >= target){
                    //if(sum == target){                    
                        minimum=Math.min(window,minimum);
                    // }
                    
                    window--;
                    sum-=nums[i-window];
                }

                
        }

        if(minimum == Integer.MAX_VALUE){
            return 0;
        }
        return minimum;

    }
}