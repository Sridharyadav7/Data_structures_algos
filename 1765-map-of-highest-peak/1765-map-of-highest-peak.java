class Solution {
    public int[][] highestPeak(int[][] isWater) {
        int rows = isWater.length;
        int cols = isWater[0].length;

        Queue<Pair> que = new LinkedList<>();
        int heights[][] = new int[rows][cols];
        for (int arr[]: heights) {
            Arrays.fill(arr, -1);
        }

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (isWater[i][j] == 1) {
                    heights[i][j] = 0;
                    que.add(new Pair(i, j));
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

                if (newRow < rows && newRow >= 0 && newCol < cols && newCol >= 0 && heights[newRow][newCol] == -1) {
                    heights[newRow][newCol] = heights[row][col] + 1;
                    que.add(new Pair(newRow, newCol));
                }
            }
        }

        return heights;
    }
}

class Pair {
    int row, col;

    public Pair (int _row, int _col) {
        this.row = _row;
        this.col = _col;
    }
}