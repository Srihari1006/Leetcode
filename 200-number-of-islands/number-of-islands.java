class Solution {
    public int numIslands(char[][] g) {
        int[] dx = {-1,0,1,0};
        int[] dy = {0,1,0,-1};
        int ans = 0;
        int r = g.length;
        int c = g[0].length;
        // Queue<Integer> q = new LinkedList<>();
        for(int i = 0;i<r;i++){
            for(int j = 0;j<c;j++){
                if(g[i][j] == '1'){
                dfs(g,i,j);
                ans++;}
            }
        }
        return ans;
    }
    public void dfs(char[][] g,int r,int c){
        if(r < 0 || c < 0|| r >= g.length || c >= g[0].length || g[r][c] == '0') return;
        g[r][c] = '0';
        // for(int i = 0;i<4;i++){
            dfs(g,r-1,c);
            dfs(g,r,c+1);
            dfs(g,r+1,c);
            dfs(g,r,c-1);
        // }
    }
}