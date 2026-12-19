class Solution {
   
    public int lengthOfLongestSubstring(String s) {
        int max=0;
        int l=0;
        int lastseen[]=new int[128];
        for(int r=0;r<s.length();r++)
        {
            char c=s.charAt(r);
            l=Math.max(lastseen[c],l);
            max=Math.max(max,r-l+1);
            lastseen[c]=r+1;
        }
        return max;
    }

    }

