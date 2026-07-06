package com.jdevrohany.oneyeardsa.week1;

public class NumberOfIsland {
    public int numIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        int totalCount = 0;

        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(grid[i][j] == '1'){
                    totalCount++;
                    dfs(grid, i, j);
                }
            }
        }
        return totalCount;
    }

    public void dfs(char[][] grid, int row, int col){
        int n = grid.length;
        int m = grid[0].length;
        //dir : top, bottom, left, right
        int[][] dir = {{-1,0}, {1,0}, {0,-1}, {0,1}};
        //mark the current as visited
        grid[row][col]='0';
        for(int i=0; i<dir.length; i++){
            int newRow = row + dir[i][0];
            int newCol = col + dir[i][1];
            if(newRow>=0 && newRow<n && newCol >=0 && newCol<m && grid[newRow][newCol]=='1'){
                dfs(grid, newRow, newCol);
            }
        }
    }
}
