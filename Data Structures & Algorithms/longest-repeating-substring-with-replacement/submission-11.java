class Solution {
    public int characterReplacement(String s, int k) {
        int l=0,r=0;
        int maxLen=0;
        int maxFreq=0;
        int freq[]=new int[26];

        while(r<s.length()){
            // hm.put(s.charAt(r),hm.getOrDefault(s.charAt(r),0)+1);

            freq[s.charAt(r)-'A']++;
            maxFreq=Math.max(maxFreq,freq[s.charAt(r)-'A']);
           

            while((r-l+1)-maxFreq>k){
                 freq[s.charAt(l)-'A']--;
                l++;
            }

            maxLen=Math.max(maxLen,r-l+1);
            r++;
        }

        return maxLen;
    }
}
