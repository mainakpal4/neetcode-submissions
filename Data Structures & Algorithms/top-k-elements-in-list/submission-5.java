class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> hm=new HashMap<>();//key=el,val=freq

        for(int i:nums){
            hm.put(i,hm.getOrDefault(i,0)+1);
        }

        PriorityQueue<int[]> hp=new PriorityQueue<>((a,b)->a[0]-b[0]);

        for(Map.Entry<Integer,Integer> mp : hm.entrySet()){
            hp.offer(new int[]{mp.getValue(),mp.getKey()});
            if(hp.size()>k){
                hp.poll();
            }

        }

        int res[]=new int[k];
        for(int i=0;i<k;i++){
            res[i]=hp.poll()[1];
        }
        return res;
    }
}
