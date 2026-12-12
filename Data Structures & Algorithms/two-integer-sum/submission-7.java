class Solution {
    public int[] twoSum(int[] nums, int target) {
        // int j = nums.length-1;
        // int i=0;
        
        // while(i<j){
        //     int sum = Math.abs(nums[i]+nums[j]);
        //     if(sum==target)
        //     return new int[]{i,j};
        //     else if(sum>Math.abs(target))
        //     j--;
        //     else
        //     i++;
        // }
        // return new int[]{};

        HashMap<Integer,Integer> hm=new HashMap<>();
        int i=0;
        
        while(i<nums.length){
            int n=nums[i];
            int diff=target-n;
            if(hm.containsKey(diff)){
                return new int[]{hm.get(diff),i};
            }
            hm.put(n,i);
            i++;
        }

        return new int[]{};


    }
}
