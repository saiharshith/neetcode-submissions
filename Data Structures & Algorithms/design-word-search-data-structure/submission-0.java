class WordDictionary {
    class TrieNode{
        TrieNode[] children;
        boolean isEnd;

        TrieNode(){
            this.children = new TrieNode[26];
            this.isEnd = false;
        }
    }

    TrieNode root;


    public WordDictionary() {
        root = new TrieNode();
    }

    public void addWord(String word) {
        TrieNode curr = root;

        for(int i=0;i<word.length();i++){
            int index = word.charAt(i)-'a';

            if(curr.children[index]==null){
                curr.children[index]= new TrieNode();
            }
            curr = curr.children[index];
        }

        curr.isEnd = true;    
    }

    private boolean internalSearch(TrieNode newRoot, String word){
        TrieNode curr = newRoot;

        for(int i=0;i<word.length();i++){
            if(word.charAt(i)=='.'){
                if(i==word.length()-1){
                    for(int j=0;j<26;j++){
                        if(curr.children[j]!=null && curr.children[j].isEnd){
                            return true;
                        }
                    }
                    return false;    
                }else{
                    for(int j=0;j<26;j++){
                        if(curr.children[j]!=null && internalSearch(curr.children[j],word.substring(i+1))){
                            return true;
                        }
                    }

                    return false;  
                }  
            }else{
                int index = word.charAt(i)-'a';

                if(curr.children[index]==null){
                    return false;
                }

                curr=curr.children[index];
            }
        }

        return curr.isEnd;    
    }

    public boolean search(String word) {
        return internalSearch(root,word);    
    }
}
