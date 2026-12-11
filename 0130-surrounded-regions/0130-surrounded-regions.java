class Solution {

    void dfs(int i , int j , char[][] board , int[][] vis){
        if(i < 0 || j < 0 || i >= board.length || j >= board[0].length) return;

        if(vis[i][j] == 0 && board[i][j] == 'O'){
            vis[i][j] = 1;
            dfs(i+1,j,board,vis);
            dfs(i-1,j,board,vis);
            dfs(i,j+1,board,vis);
            dfs(i,j-1,board,vis);
        }
    }
    public void solve(char[][] board) {
        int n = board.length;
        int m = board[0].length;

        int[][] vis = new int[n][m];

        for(int i=0;i<n;i++){
            if(board[i][0] == 'O'){
            dfs(i,0,board,vis);
            }
            if(board[i][m-1] == 'O'){
            dfs(i,m-1,board,vis);
            }
            }
        
        for(int j = 0;j<m;j++){
            if(board[0][j] == 'O'){
            dfs(0,j,board,vis);
            }
            if(board[n-1][j] == 'O'){
            dfs(n-1,j,board,vis);
            }
            }

            for(int i = 0;i<n;i++){
                for(int j = 0;j<m;j++){
                    if(vis[i][j] == 0 && board[i][j] == 'O'){
                        board[i][j] = 'X';
                    }
                }
            }
    }
}