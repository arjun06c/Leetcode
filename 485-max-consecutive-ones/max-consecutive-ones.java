class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int n=nums.length;
        int left=0;
        int right=0;
        int max=0;
        int count=0;
        while(right<n)
        {
            if(nums[right]==0)
            {
                left=right;
                left++;
            }
            else if(nums[right]==1)
            {
                max=Math.max(max,(right-left+1));
            }
            right++;
        }
        
        return max;
    }
}