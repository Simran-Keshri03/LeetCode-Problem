
class Solution {
    public int snakesAndLadders(int[][] board) {
        int n = board.length;
        int target = n * n;

        boolean[] visited = new boolean[target + 1];

        Queue<Integer> queue = new LinkedList<>();
        queue.offer(1);
        visited[1] = true;

        int moves = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();

            while (size-- > 0) {
                int curr = queue.poll();

                if (curr == target) {
                    return moves;
                }

                for (int dice = 1; dice <= 6; dice++) {
                    int next = curr + dice;

                    if (next > target) {
                        break;
                    }

                    int[] pos = getPosition(next, n);

                    int r = pos[0];
                    int c = pos[1];

                    if (board[r][c] != -1) {
                        next = board[r][c];
                    }

                    if (!visited[next]) {
                        visited[next] = true;
                        queue.offer(next);
                    }
                }
            }

            moves++;
        }

        return -1;
    }

    private int[] getPosition(int num, int n) {
        int rowFromBottom = (num - 1) / n;
        int col = (num - 1) % n;

        int row = n - 1 - rowFromBottom;

        if (rowFromBottom % 2 == 1) {
            col = n - 1 - col;
        }

        return new int[]{row, col};
    }
}
