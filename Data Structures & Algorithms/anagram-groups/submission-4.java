class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> hm=new HashMap<>();

        for (String s : strs){
            char count[]=new char[26];
            for(char c:s.toCharArray()){
                count[c-'a']++;
            }
            String key=new String(count);
            hm.putIfAbsent(key,new ArrayList<>());
            hm.get(key).add(s);
        }

        return new ArrayList<>(hm.values());
    }
}
