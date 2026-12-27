class Solution(object):
    def maxSubArray(self, nums):
        ma=float('-inf')
        sum=0
        for n in nums:
                sum+=n
                if sum>ma:
                    ma=sum
                if sum<0 :
                    sum=0
                    # l+=1
        return ma