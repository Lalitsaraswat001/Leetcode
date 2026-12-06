class Solution {

    void dfs(int[][] isConnected, int node, boolean[] vis){
        vis[node] = true;

        for(int j = 0; j<isConnected.length; j++){
            if(isConnected[node][j] == 1 && !vis[j]){
                dfs(isConnected, j, vis);
            }
        }
    }

    public int findCircleNum(int[][] isConnected) {
        boolean[] vis = new boolean[isConnected.length];
        int count = 0;

        for(int i = 0; i<isConnected.length; i++){
            if(!vis[i]){
                count++;
                dfs(isConnected, i, vis);
            }
        }
        return count;
    }
}