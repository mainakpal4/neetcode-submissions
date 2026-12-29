class Solution {
    public int characterReplacement(String s, int k) {
        int l=0,r=0;
        int maxLen=0;
        int maxFreq=0;
         Map<Character,Integer> hm=new HashMap<>();

        while(r<s.length()){
             hm.put(s.charAt(r),hm.getOrDefault(s.charAt(r),0)+1);
             maxFreq=Math.max(maxFreq,hm.get(s.charAt(r)));
           
           

            // while(i>=l && i<=r ){
               
            //     // if(hm.get(s.charAt(i)>maxFreq))
               
            // }

            while((r-l+1)-maxFreq>k){
                hm.put(s.charAt(l),hm.get(s.charAt(l))-1);
                l++;
            }

            maxLen=Math.max(maxLen,r-l+1);
            r++;
        }

        return maxLen;
    }
}
