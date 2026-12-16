class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        int n=nums.length;
        int left=0;
        int right=0;
        HashMap<Integer,Integer>res=new HashMap<>();
        while(right<n)
        {
            if(res.containsKey(nums[right]))
            {
                int diff=right-res.get(nums[right]);
                if(diff<=k)
                {
                    return true;
                }

            }
            res.put(nums[right],right);
            right++;
        }
        return false;
        
    }
}