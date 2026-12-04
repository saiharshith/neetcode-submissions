class Solution {
    class TrieNode{
        TrieNode[] children;
        String word;

        TrieNode(){
            this.children = new TrieNode[26];
            //word will be null by default if we don't initialize
        }
    }

    int[][] directions = {{-1,0},{1,0},{0,-1},{0,1}};

    private void dfs(char[][] board,int row, int col, TrieNode root, List<String> answer){
        if(row<0 || col<0 || row==board.length || col==board[0].length){
            return;
        }
        if(board[row][col]=='#'){
            return;
        }

        int index = board[row][col]-'a';
        if(root.children[index]==null){
            return;
        }

        root = root.children[index];

        if(root.word!=null){
            answer.add(root.word);
            root.word=null;
        }


        for(int[] direction : directions){
            int newRow = row+direction[0];
            int newCol = col+direction[1];
            char c = board[row][col];
            board[row][col]='#';
            dfs(board,newRow,newCol,root,answer);
            board[row][col]=c;    
        }

    }
    public List<String> findWords(char[][] board, String[] words) {
        TrieNode root = new TrieNode();
        TrieNode curr;
        for(String word : words){
            curr=root;
            for(int i=0;i<word.length();i++){
                int index = word.charAt(i)-'a';
                if(curr.children[index]==null){
                    curr.children[index]=new TrieNode();
                }
                curr = curr.children[index];
            }
            curr.word=word;    
        }

        List<String> answer = new ArrayList<>();

        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[0].length;j++){
                dfs(board,i,j,root,answer);
            }
        }

        return answer;
            
    }
}
