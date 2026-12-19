class Solution {
    public int lengthOfLongestSubstring(String s) {
        if(s.length()<=1)return s.length();
        Set<Character> hs=new HashSet<>();
        int length=0;

        hs.add(s.charAt(0));
        int l=0,r=1;

        while(r<s.length()){
            while(hs.contains(s.charAt(r))){
                length=Math.max(length,r-l);
                hs.remove(s.charAt(l));
                l++;
            }
            
                hs.add(s.charAt(r));
                r++;
            
        }

        return Math.max(length,hs.size());

    }
}
