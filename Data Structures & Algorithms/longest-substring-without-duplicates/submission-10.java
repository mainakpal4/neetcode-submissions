class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> hs=new HashSet<>();

        int i=0,j=0;
        int ans=0;


        while(j<s.length() && i<=j){
            
            if(hs.contains(s.charAt(j))){
                hs.remove(s.charAt(i));
                i++;
            }
            else{
                hs.add(s.charAt(j));
                j++;
            }
            ans=Math.max(ans,j-i);
        }

        return ans;
    }
}
