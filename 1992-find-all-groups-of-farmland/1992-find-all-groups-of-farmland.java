class Solution {
    int m;
    int n;

    public int[][] findFarmland(int[][] land) {
        m = land.length;
        n = land[0].length;
        List<int[]> list = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (land[i][j] == 1) {
                    int curr[] = bfs(land, i, j);
                    list.add(curr);
                }
            }
        }

        int res[][] = new int[list.size()][4];

        for (int i = 0; i < list.size(); i++) {
            res[i] = list.get(i);
        }

        return res;
    }
    public int[] bfs(int land[][], int row, int col) {
        Queue<Pair> que = new LinkedList<>();
        int delRow[] = {-1, 0, 1, 0};
        int delCol[] = {0, -1, 0, 1};
        que.add(new Pair(row, col));
        land[row][col] = 0;
        int r1 = row;
        int c1 = col;
        int r2 = 0;
        int c2 = 0;

        while (!que.isEmpty()) {
            Pair curr = que.poll();
            row = curr.row;
            col = curr.col;
            r2 = row;
            c2 = col;

            for (int i = 0; i < 4; i++) {
                int newRow = row + delRow[i];
                int newCol = col + delCol[i];

                if (newRow < m && newRow >= 0 && newCol < n && newCol >= 0 && land[newRow][newCol] == 1) {
                    que.add(new Pair(newRow, newCol));
                    land[newRow][newCol] = 0;
                }
            }
        }

        return new int[]{r1, c1, r2, c2};
    }
}

class Pair {
    int row;
    int col;

    public Pair (int _row, int _col) {
        this.row = _row;
        this.col = _col;
    }
}