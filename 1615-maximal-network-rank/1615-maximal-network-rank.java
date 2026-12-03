class Solution {
    public int maximalNetworkRank(int n, int[][] roads) {
        int[] degree = new int[n];
        boolean[][] connect = new boolean[n][n];
        for(int[] arr : roads){
            int u = arr[0];
            int v = arr[1];
            degree[u]++;
            degree[v]++;
            connect[u][v]=true;
            connect[v][u]=true;
        }
        int ans = 0;
        for(int i = 0; i < n; i++) {
            for(int j = i + 1; j < n; j++) {
                int rank = degree[i] + degree[j];
                if(connect[i][j]) {
                    rank--;
                }
                ans = Math.max(ans, rank);
            }
        }
        return ans;
    }
}