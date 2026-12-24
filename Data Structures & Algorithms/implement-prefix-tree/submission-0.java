class PrefixTree {
    static class Node{
       Node chars[] = new Node[26];
       boolean isEnd;

       public boolean contains(char ch){
        return chars[ch-'a']!=null;
       } 
    }
    Node root;
    public PrefixTree() {
        root = new Node();    }

    public void insert(String word) {
        Node temp = root;
        for(char ch:word.toCharArray()){
            if(!temp.contains(ch)){
                temp.chars[ch-'a'] = new Node();
            }
            temp = temp.chars[ch-'a'];
        }
        temp.isEnd = true;
    }

    public boolean search(String word) {
        Node temp = root;
         for(char ch:word.toCharArray()){
            if(!temp.contains(ch)){return false;}
            temp = temp.chars[ch-'a'];
        }
        return temp.isEnd;
    }

    public boolean startsWith(String prefix) {
        Node temp = root;
        for(char ch:prefix.toCharArray()){
            if(!temp.contains(ch)){return false;}
            temp = temp.chars[ch-'a'];
        }
        return true;
    }
}
