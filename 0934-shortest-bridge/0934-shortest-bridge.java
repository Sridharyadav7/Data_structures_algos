class Solution {
    int m;
    int n;
    int[] delRow = {-1, 0, 1, 0};
    int[] delCol = {0, 1, 0, -1};

    public int shortestBridge(int[][] grid) {
        m = grid.length;
        n = grid[0].length;
        Queue<Pair> que = new ArrayDeque<>();
        boolean vis[][] = new boolean[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    bfs(grid, que, vis, i, j);
                    break;
                }
            }
            if (!que.isEmpty()) {
                break;
            }
        }
        
        while (!que.isEmpty()) {
            Pair curr = que.poll();
            int row = curr.row;
            int col = curr.col;
            int flips = curr.flips;

            for (int i = 0; i < 4; i++) {
                int newRow = row + delRow[i];
                int newCol = col + delCol[i];

                if (newRow < m && newRow >= 0 && newCol < n && newCol >= 0 && !vis[newRow][newCol]) {
                    if (grid[newRow][newCol] == 1) {
                        return flips;
                    }
                    que.add(new Pair(newRow, newCol, flips + 1));
                    vis[newRow][newCol] = true;
                }
            }
        }

        return 0;
    }

    public void bfs(int[][] grid, Queue<Pair> q, boolean vis[][], int row, int col) {
        Queue<Pair> que = new ArrayDeque<>();
        que.add(new Pair(row, col, 0));
        vis[row][col] = true;

        while (!que.isEmpty()) {
            Pair curr = que.poll();
            q.add(curr);
            row = curr.row;
            col = curr.col;

            for (int i = 0; i < 4; i++) {
                int newRow = row + delRow[i];
                int newCol = col + delCol[i];

                if (newRow < m && newRow >= 0 && newCol < n && newCol >= 0 && !vis[newRow][newCol] && grid[newRow][newCol] == 1) {
                    que.add(new Pair(newRow, newCol, 0));
                    vis[newRow][newCol] = true;
                }
            }
        }
    }
}

class Pair {
    int row;
    int col;
    int flips;

    public Pair (int _row, int _col, int _flips) {
        this.row = _row;
        this.col = _col;
        this.flips = _flips;
    }
}