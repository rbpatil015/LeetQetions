class Solution {
    public int longestOnes(int[] nums, int k) {
      int left=0;
        int longest=0;
            int zeros=0;
            for(int right=0; right<nums.length; right++){
                // window expansatino
                if(nums[right]==0){
                        zeros++;
                }
                // shrinking window
                while(zeros > k){
                        if(nums[left]==0){
                                zeros--;
                        }left++;
                }

                // calculating window 
                int window=right-left+1;
                longest=Math.max(longest,window);
            }

            return longest;

    }
}