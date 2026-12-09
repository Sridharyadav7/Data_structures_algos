class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        Queue<Pair> que = new LinkedList<>();
        int res[][] = new int[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (mat[i][j] == 0) {
                    que.add(new Pair(i, j));
                }
                else {
                    res[i][j] = Integer.MAX_VALUE;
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

                if (newRow < m && newRow >=0 && newCol < n && newCol >= 0 && res[newRow][newCol] == Integer.MAX_VALUE) {
                    res[newRow][newCol] = 1 + res[row][col];
                    que.add(new Pair(newRow, newCol));
                }
            }
        }

        return res;
    }
}

class Pair {
    int row, col;

    public Pair(int _row, int _col) {
        this.row = _row;
        this.col = _col;
    }
}