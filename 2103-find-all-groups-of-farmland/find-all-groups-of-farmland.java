class Solution {
    int m, n;
    int[][] land;
    
    public int[][] findFarmland(int[][] land) {
         this.land = land;
         m = land.length;
         n = land[0].length;

         boolean[][] visited = new boolean[m][n];
        List<int[]> lis = new ArrayList<>();
        int row = 0;
         for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){

                if(land[i][j] == 1 && !visited[i][j]){
                     int end[]  = traverse(i, j, visited);
                     lis.add(new int[] {i, j, end[0], end[1]});
                }
            }
         }
         int [][] result = new int[lis.size()][4];
         for(int i = 0; i < lis.size(); i++){
            result[i] = lis.get(i);
         }
         return result;
    }

    public int[] traverse(int i, int j, boolean[][]visited){
        if(i >= m || j >= n || visited[i][j] || land[i][j] == 0){
            return new int[] {0,0};
        }
        visited[i][j] = true;
        int[] down = traverse(i+1, j, visited);
        int[] right = traverse(i, j+1, visited);

        return new int[] {Math.max(down[0], Math.max(i, right[0])), Math.max(down[1],  Math.max(j, right[1]))};
    }
}