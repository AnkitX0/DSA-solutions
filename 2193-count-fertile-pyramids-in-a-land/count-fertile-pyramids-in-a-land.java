class Solution {
    int m = 0;
    int n = 0;
    int grid[][];
    public int countPyramids(int[][] grid) {
        m = grid.length;
        n = grid[0].length;
        this.grid = grid;

        int[][] reverse = new int[m][n];
        for(int i = 0; i < m; i++){
            reverse[m-i-1] = grid[i].clone();
        }
        int counter = traverse(grid);
        counter += traverse(reverse);
        
        return counter;
    }

    public int traverse(int[][] grid){
        int count = 0;
        for(int i= 1; i < m; i++){
            for(int j = 1; j < n-1; j++){
                if(grid[i][j] == 1 && grid[i-1][j] > 0){
                    grid[i][j] = Math.min(grid[i-1][j-1], grid[i-1][j+1]) + 1;
                     count += grid[i][j] - 1;
                }
            }
        }
        return count;
    }

}