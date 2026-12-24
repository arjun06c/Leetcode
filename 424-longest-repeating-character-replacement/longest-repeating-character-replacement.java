class Solution {
    public int characterReplacement(String s, int k) {
        int n=s.length();
        int left=0;
        int right=0;
        int maxfre=0;
        int max=Integer.MIN_VALUE;
        HashMap<Character,Integer>res=new HashMap<>();


        while(right<n)
        {
            char ch=s.charAt(right);
            res.put(ch,res.getOrDefault(ch,0)+1);

            maxfre=Math.max(maxfre,res.get(ch));

            while(((right-left+1)-(maxfre))>k )
            {
                char leftch=s.charAt(left);
                res.put(leftch,res.get(leftch)-1);
                if(res.get(leftch)==0)
                {
                    res.remove(leftch);
                }
                left++;
            }
            max=Math.max(max,(right-left+1));
            right++;

        }
        return max;

        
    }
}