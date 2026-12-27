class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int l=1;
       
        int maxVal=Integer.MIN_VALUE;
        int minSpeed=Integer.MAX_VALUE;

        for(int i:piles){
            maxVal=Math.max(maxVal,i);
        }

        int r=maxVal;

        while(l<=r){
            int mid=l+(r-l)/2;
            long time=0;

            for(int i:piles){
            time+=Math.ceil((double)i/mid);}

            if(time>h){
                l=mid+1;
            }
            else{
                minSpeed=mid;
                r=mid-1;
            } 
        }
        

        return minSpeed;
    }
}
