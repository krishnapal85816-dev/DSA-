
class Solution {

    int count = 0;
    int total = 0;

    public int uniquePathsIII(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        int startRow = 0;
        int startCol = 0;

        // Count all non-obstacle cells
        for (int i = 0; i < m; i++) {

            for (int j = 0; j < n; j++) {

                if (grid[i][j] != -1) {
                    total++;
                }

                if (grid[i][j] == 1) {
                    startRow = i;
                    startCol = j;
                }
            }
        }

        dfs(grid, startRow, startCol, 1);

        return count;
    }

    public void dfs(int[][] grid, int i, int j, int visited) {

        // Boundary check
        if (i < 0 || j < 0 ||
            i >= grid.length || j >= grid[0].length ||
            grid[i][j] == -1) {
            return;
        }

        // Ending cell found
        if (grid[i][j] == 2) {

            if (visited == total) {
                count++;
            }

            return;
        }

        // Save original value
        int temp = grid[i][j];

        // Mark as visited
        grid[i][j] = -1;

        // Explore 4 directions
        dfs(grid, i + 1, j, visited + 1); // Down

        dfs(grid, i - 1, j, visited + 1); // Up

        dfs(grid, i, j + 1, visited + 1); // Right

        dfs(grid, i, j - 1, visited + 1); // Left

        // Backtrack: Restore original value
        grid[i][j] = temp;
    }
}

