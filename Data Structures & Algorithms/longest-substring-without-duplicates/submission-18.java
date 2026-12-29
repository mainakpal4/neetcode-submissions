class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> hs=new HashSet<>();
        int l=0,r=0;
        int maxLen=0;

        while(r<s.length()){
            char c = s.charAt(r);

            while(hs.contains(c)){
                hs.remove(s.charAt(l));
                l++;              
            }

            hs.add(c);
            maxLen=Math.max(maxLen,r-l+1);
             r++;
        }

return Math.max(hs.size(),maxLen);

        
    }
}
