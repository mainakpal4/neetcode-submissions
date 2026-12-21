class Solution {

    public String encode(List<String> strs) {
        StringBuilder st=new StringBuilder();

        for(String s:strs){
            st.append(s.length());
            st.append('#').append(s);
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
            // String s=str.substring(j+1,j+len+1);
            // ls.add(s);
            i=j+1;
            j=j+len+1;
            ls.add(str.substring(i,j));
            i=j;

        }

        return ls;

    }
}
