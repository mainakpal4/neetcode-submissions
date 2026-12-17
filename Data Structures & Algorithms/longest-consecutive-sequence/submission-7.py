class Solution:
    def longestConsecutive(self, nums: List[int]) -> int:
        st=set(nums)

        # for i in range(len(nums)):
        #     st.add(nums[i])

        longest=0

        for i in range(len(nums)):
            if(not nums[i]-1 in st):
                length=1
                while nums[i]+length in st:
                    length+=1
                longest=max(longest,length)
        
        return longest
                
                
