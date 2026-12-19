class Pair{
    int i;
    int j;
    Pair(int i,int j){
        this.i =i;
        this.j = j;
    }
}
class Solution {
    public int orangesRotting(int[][] grid) {
        int ans = 0;
        int f = 0;
        int dx[] = {-1,0,1,0};
        int dy[] = {0,1,0,-1};
        int r = grid.length;
        int c = grid[0].length;
        boolean[][] visited = new boolean[r][c];
        Queue<Pair> q = new LinkedList<>();
        for(int i = 0;i<r;i++){
            for(int j = 0;j<c;j++){
                if(grid[i][j] == 1) f++;
                if(grid[i][j] == 2){q.add(new Pair(i,j));
                visited[i][j] = true;}
            }
        }
        if(f == 0) return 0;
        else {
            while(!q.isEmpty() && f>0){
                int s = q.size();
                for(int l = 0;l<s;l++){
                    Pair p = q.remove();
                    int i = p.i; 
                    int j = p.j;
                    for(int k = 0;k<4;k++){
                        int newi = i+dx[k];
                        int newj = j+dy[k];
                        if(newi >= 0 && newi < r && newj >=0 && newj <c && !visited[newi][newj] && grid[newi][newj] == 1){
                            q.add(new Pair(newi,newj));
                            visited[newi][newj] = true;
                            f--;
                        }
                    }
                }
                ans++;
            }
        }
        return f == 0?ans:-1;
    }
}