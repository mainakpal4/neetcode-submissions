class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> ls=new ArrayList<>();

        Arrays.sort(nums);

        for(int i=0;i<nums.length;i++){
            if(nums[i]>0)break;
            if(i>0 && nums[i]==nums[i-1])continue;

            int st=i+1;
            int end=nums.length-1;

            while(st<end){
                if(nums[i] + nums[st] + nums[end] > 0){
                    end--;
                }
                else if (nums[i] + nums[st] + nums[end] < 0){
                    st++;
                }
                else{
                    ls.add(List.of(nums[i], nums[st],nums[end]));
                    st++;
                    while(nums[st]==nums[st-1] && st<end){
                        st++;
                    }
                }
            }

        }

        return ls;
    }
}
