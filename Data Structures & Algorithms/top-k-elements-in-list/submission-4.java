class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        
        HashMap<Integer,Integer> hm=new HashMap<>();

        for(int i:nums){
            hm.put(i,hm.getOrDefault(i,0)+1);
        }

        List<int[]> ls=new ArrayList<>();

        for(Map.Entry<Integer,Integer> entry:hm.entrySet()){
            ls.add(new int[]{entry.getValue(),entry.getKey()});
        }

        ls.sort((a,b)->(b[0]-a[0]));

        int[] res = new int[k];
        for (int i = 0; i < k; i++) {
            res[i] = ls.get(i)[1];
        }
        return res;



    }
}
