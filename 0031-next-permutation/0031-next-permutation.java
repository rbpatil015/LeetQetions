class Solution {
    public void nextPermutation(int[] nums) {
      int pivotIndx=-1;
                for(int i=nums.length-2; i>=0; i--){
                     if(nums[i]<nums[i+1]){
                        pivotIndx=i;
                        
                        break;
                     }   
                }      
                
                if(pivotIndx!=-1){
                int nextgreater=0;
                 for(int i=nums.length-1; i>=0; i--){
                     if(nums[i]>nums[pivotIndx]){
                        nextgreater=i;
                        break;
                     }   
                }  
            

                int temp=nums[pivotIndx];
                nums[pivotIndx]=nums[nextgreater];
                nums[nextgreater]=temp;

            }    
                nums=reverse(nums,pivotIndx+1,nums.length-1);
                System.out.println(Arrays.toString(nums));

        }

        public static int[] reverse(int nums[],int start,int end){
                while(start < end){
                        int temp=nums[start];
                        nums[start]=nums[end];
                        nums[end]=temp;
                    start++;
                    end--;
                }
            return nums;
        }    
    
}