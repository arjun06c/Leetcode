class Solution {
    public int subarraySum(int[] nums, int k) {

        int n=nums.length;
        int prefix=0;
        HashMap<Integer,Integer>res=new HashMap<>();
        int count=0;
        res.put(0,1);
        for(int i=0;i<n;i++)
        {
           prefix+=nums[i];
           int val=prefix-k;
           if(res.containsKey(val))
           {
            count+=res.get(val);
           }
           res.put(prefix,res.getOrDefault(prefix,0)+1);
        }
        return count;
        
    }
}