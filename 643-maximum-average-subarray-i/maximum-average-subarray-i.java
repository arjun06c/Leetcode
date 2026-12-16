class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int n=nums.length;
        int sum=0;
        int left=0;
        int right=0;
        double avg=0.0;
        double max=Double.NEGATIVE_INFINITY;
        while(right<n)
        {
            sum+=nums[right];
            if((right-left+1)>k)
            {
               sum-=nums[left];
               left++;
            }
            if((right-left+1)==k)
            {
            avg=(double)sum/k;
            max=Math.max(avg,max);
            }
            right++;
        }

        return max;
    }
}