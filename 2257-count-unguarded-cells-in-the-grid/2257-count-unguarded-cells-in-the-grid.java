class Solution {
    public int countUnguarded(int m, int n, int[][] guards, int[][] walls) {
        int[][] grid = new int[m][n];
        for (int[] g : guards) {
            grid[g[0]][g[1]] = 1;
        }
        for (int[] w : walls) {
            grid[w[0]][w[1]] = 2;
        }
        for (int[] g : guards) {
            int r = g[0];
            int c = g[1];
            int i = r - 1;
            while (i >= 0 && grid[i][c] != 1 && grid[i][c] != 2) {
                grid[i][c] = 3;
                i--;
            }
            i = r + 1;
            while (i < m && grid[i][c] != 1 && grid[i][c] != 2) {
                grid[i][c] = 3;
                i++;
            }
            int j = c - 1;
            while (j >= 0 && grid[r][j] != 1 && grid[r][j] != 2) {
                grid[r][j] = 3;
                j--;
            }
            j = c + 1;
            while (j < n && grid[r][j] != 1 && grid[r][j] != 2) {
                grid[r][j] = 3;
                j++;
            }
        }
        int count = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) {
                    count++;
                }
            }
        }
        return count;
    }
}