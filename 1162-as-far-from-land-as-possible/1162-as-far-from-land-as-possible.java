class Solution {
    int m;
    int n;

    public int maxDistance(int[][] grid) {
        m = grid.length;
        n = grid[0].length;
        Queue<Pair> que = new ArrayDeque<>();
        boolean vis[][] = new boolean[m][n];
        int res = -1;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    que.add(new Pair(i, j, 0));
                    vis[i][j] = true;
                }
            }
        }

        int delRow[] = {-1, 0, 1, 0};
        int delCol[] = {0, -1, 0, 1};

        while (!que.isEmpty()) {
            Pair curr = que.poll();
            int row = curr.row;
            int col = curr.col;

            for (int i = 0; i < 4; i++) {
                int newRow = row + delRow[i];
                int newCol = col + delCol[i];

                while (newRow < m && newRow >= 0 && newCol < n && newCol >= 0 && !vis[newRow][newCol]) {
                    int newDis = 1 + curr.dis;
                    que.add(new Pair(newRow, newCol, newDis));
                    vis[newRow][newCol] = true;
                    res = Math.max(res, newDis);
                }
            }
        }

        return res;
    }
}

class Pair {
    int row;
    int col;
    int dis;

    public Pair (int _row, int _col, int _dis) {
        this.row = _row;
        this.col = _col;
        this.dis = _dis;
    }
}