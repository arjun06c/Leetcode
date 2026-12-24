class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n=s.length();
        int left=0;
        int right=0;
        int max=Integer.MIN_VALUE;
        if(s.equals(""))
        {
            return left;
        }
        HashMap<Character,Integer>res=new HashMap<>();
        while(right<n)
        {
            char ch=s.charAt(right);
             while(res.containsKey(ch))
            {
                char leftch=s.charAt(left);
                res.put(leftch,res.get(leftch)-1);
                if(res.get(leftch)==0)
                {
                    res.remove(leftch);
                }
                left++;
            }
            res.put(ch,res.getOrDefault(ch,0)+1);
            
           
            max=Math.max(max,(right-left+1));
            right++;

        }
        return max;
        
    }
}