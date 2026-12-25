class WordDictionary {
    public static class Node{
        Node chars[] = new Node[26];
        boolean isEnd = false;
        public boolean contains(char ch){return chars[ch-'a']!=null;}
    }
    Node root;
    public WordDictionary() {
        root = new Node();
    }
    public void addWord(String word) {
        Node temp = root;
        for(int i = 0; i < word.length(); i++){
            char ch = word.charAt(i);
            if(!temp.contains(ch)){temp.chars[ch-'a'] = new Node();}
            temp = temp.chars[ch-'a'];
        }
        temp.isEnd = true;
    }
    public boolean search(String word) {
        Queue<Node> q = new ArrayDeque<>();
        q.offer(root);
        for(int i = 0;i<word.length() && !q.isEmpty();i++){
            char ch = word.charAt(i);
            int n = q.size();
            for(int s = 0;s<n;s++){
                Node node = q.poll();
                if(ch == '.'){
                    for(Node child:node.chars){
                        if(child!=null){
                            q.offer(child);
                        }
                    }
                }
                else if(node.contains(ch)){
                    q.offer(node.chars[ch-'a']);
                }
            }
        }
        while(!q.isEmpty()){
            if(q.poll().isEnd == true){return true;}
        }
        return false; 
    }
}
