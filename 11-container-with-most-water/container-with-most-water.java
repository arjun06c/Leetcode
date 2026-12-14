class Solution {
    public int maxArea(int[] height) {
        
        int n=height.length;
        int left=0;
        int right=n-1;
        int ans=-1;
        int max=Integer.MIN_VALUE;
        while(left<right)
        {
          ans=(right-left)*Math.min(height[left],height[right]);
          max=Math.max(max,ans);
          if(height[left]<height[right])
          {
            left++;
          }
          else{
            right--;
          }

        }
        return max;
    }
}