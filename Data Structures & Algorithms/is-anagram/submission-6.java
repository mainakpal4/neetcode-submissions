class Solution {
    public boolean isAnagram(String s, String t) {
if(t.length()!=s.length()) return false;
        Map<Character,Integer> hm=new HashMap<>();
        int i=0;

        while(i<s.length()){
            // if(hm.containsKey(s.charAt(i))){
                hm.put(s.charAt(i),hm.getOrDefault(s.charAt(i),0)+1);
            // }
            i++;
        }
        i=0;

        while(i<t.length()){
            int count=hm.getOrDefault(t.charAt(i),0);
            if(count==0){
                return false;
            }
            else hm.put(t.charAt(i),count-1);
            i++;
            
        }

// if(hm.isEmpty())
// return true;
// else
// return false;
        return true;
    
    }
}
