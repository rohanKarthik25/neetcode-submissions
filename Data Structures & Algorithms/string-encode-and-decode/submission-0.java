class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for(String s:strs){
            sb.append(s.length()).append("#").append(s);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> l = new ArrayList<>();
        int i = 0; int j = 0;
        while(i < str.length()){
            while(j< str.length() && str.charAt(j)!='#'){
                j = j + 1;
            }
        int length = Integer.parseInt(str.substring(i,j));   
        i = j + 1;
        j = i + length;
        String sub = str.substring(i,j);
        l.add(sub);
        i = j;
        }
        return l;
    }
}
