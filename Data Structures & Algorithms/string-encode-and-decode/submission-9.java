class Solution {

    public String encode(List<String> strs) {
    if(strs.isEmpty()) return "";
    StringBuilder st=new StringBuilder();

    for(int i=0;i<strs.size();i++){
        st.append((strs.get(i)).length());
        st.append("#");
        st.append(strs.get(i));       
    }
    return st.toString();
    }

    public List<String> decode(String str) {
        if(str.length()==0) return new ArrayList<>();
        List<String> ls=new ArrayList<>();

        int i=0;

        while(i<str.length()){
            int j=i;
            while(str.charAt(j)!='#'){
                j++;
            }

            int len=Integer.parseInt(str.substring(i,j));
            i=j+1;
            j=i+len;
            ls.add(str.substring(i,j));
            i=j;
        }

        return ls;
    }
}
