class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int N = grid.length;
        if (grid[0][0] == 1 || grid[N - 1][N - 1] == 1) return -1;
        if (N == 1) return 1;

        int[] direct = {0, 1, 0, -1, 0, 1, 1, -1, -1, 1};
        Queue<int[]> q1 = new LinkedList<>(),
        q2 = new LinkedList<>();
        q1.offer(new int[] {0, 0});
        q2.offer(new int[]{ N - 1, N - 1});
        grid[0][0] = -1;
        grid[N - 1][N - 1] = -2;

        int res = 2, start = -1, end = -2;
        while (!q1.isEmpty() && !q2.isEmpty()) {
            for (int i = q1.size(); i > 0; i--) {
                int[] cell = q1.poll();
                int r = cell[0], c = cell[1];

                for (int d = 0; d < 9; d++) {
                    int nr = r + direct[d], nc = c + direct[d + 1];
                    if (nr >= 0 && nc >= 0 && nr < N && nc < N) {
                        if (grid[nr][nc] == end) return res;
                        if (grid[nr][nc] == 0) {
                            grid[nr][nc] = start;
                            q1.offer(new int[]{nr, nc});
                        }
                    }
                }
            }
            Queue<int[]> temp = q1;
            q1 = q2;
            q2 = temp;
            int tempVal = start;
            start = end;
            end = tempVal;
            res++;
        }
        return -1;
    }
    // time: O(n^2) space: O(n^2)
}