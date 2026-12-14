class Solution {
    public int[][] flipAndInvertImage(int[][] image) {
            // if(image.length==1 && image[0].length==1)
            // {image[0][0]=image[0][0]^1;
            // return image;
            // }


        for(int i=0; i<image.length; i++){
                int left=0, right=image[i].length-1;    
            while(left <= right){
                        int temp=image[i][left]^1;
                        image[i][left]=image[i][right]^1;
                        image[i][right]=temp;
                        left++;
                        right--;
                }

            // for(int k=0; k<image[i].length;k++){
            //     image[i][k]=image[i][k]^1;
            // }    
        }

        return image;  
    }
}