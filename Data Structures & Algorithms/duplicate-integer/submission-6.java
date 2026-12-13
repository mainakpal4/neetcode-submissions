class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> hs=new HashSet<>();

        int i=0;

        while(i<nums.length){
            if(hs.contains(nums[i]))
            return true;
            else
            hs.add(nums[i]);
            i++;
        }

        return false;
    }
    }
