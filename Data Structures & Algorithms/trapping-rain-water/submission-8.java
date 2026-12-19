class Solution {
    public int trap(int[] height) {
        int ans=0;
        int l=0;
        int r=height.length-1;
        int lmax=height[0];
        int rmax=height[r];

        while(l<r){
            if(height[l]<height[r]){
                l++;
                lmax=Math.max(lmax,height[l]);
                ans+=lmax-height[l];
            }
            else{
                r--;
                rmax=Math.max(rmax,height[r]);
                ans+=rmax-height[r];
            }
        }

        return ans;

    }
}
