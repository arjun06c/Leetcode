class Solution {
    public int pivotIndex(int[] nums) {
        
       int n=nums.length;
       int rightsum=0;

       for(int i=0;i<n;i++)
       {
        rightsum+=nums[i];
       }
      
        int leftsum=0;

        for(int i=0;i<n;i++)
        {
           rightsum=rightsum-nums[i];
           if(leftsum==rightsum)
           {
            return i;
           }
           else{
            leftsum+=nums[i];
           }


        }
return -1;



    }
}