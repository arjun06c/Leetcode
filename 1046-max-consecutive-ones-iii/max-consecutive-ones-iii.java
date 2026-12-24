class Solution {
    public int longestOnes(int[] nums, int k) {
        
       int n=nums.length;
       int left=0;
       int right=0;
       int count=0;
       int max=Integer.MIN_VALUE;
       HashMap<Integer,Integer>res=new HashMap<>();

       while(right<n)
       {
          res.put(nums[right],res.getOrDefault(nums[right],0)+1);
           if(nums[right]==0)
           {
            count++;
           }
           while(count>k)
           {
              res.put(nums[left],res.get(nums[left])-1);
              if(res.get(nums[left])==0)
              {
                res.remove(nums[left]);
              }
              if(nums[left]==0)
              {
                count--;
              }
              left++;
           }

         
          max=Math.max(max,(right-left+1));
          right++;
       }
      
     return max;
    }
}