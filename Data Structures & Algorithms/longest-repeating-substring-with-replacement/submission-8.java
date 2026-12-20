class Solution {
    public int characterReplacement(String s, int k) {
        int i=0,j=0;
       int maxfreq=0,maxlen=0;
       int[] freq=new int[26];

        while(j<s.length()){
            char c = s.charAt(j);
            freq[c-'A']++;
            maxfreq=Math.max(maxfreq,freq[c-'A']);

            if((j-i+1)-maxfreq>k){
               
                freq[s.charAt(i)-'A']--;
                i++;
            }
            maxlen=Math.max(maxlen,j-i+1);
            j++;
        }

        return maxlen;
    
    }
}
