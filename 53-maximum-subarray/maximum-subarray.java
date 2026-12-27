class Solution {
    public int maxSubArray(int[] nums) {
        //    public int maxSubArray(int[] nums) {
        int sum =0;
        int max = Integer.MIN_VALUE;
        for(int a : nums){
            sum+= a;
            max= Math.max(sum,max);
            if(sum < 0){
                sum =0;
            }
        }
        return max;
    }
}