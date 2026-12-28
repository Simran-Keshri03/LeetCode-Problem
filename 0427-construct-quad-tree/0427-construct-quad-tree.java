/*
// Definition for a QuadTree node.
class Node {
    public boolean val;
    public boolean isLeaf;
    public Node topLeft;
    public Node topRight;
    public Node bottomLeft;
    public Node bottomRight;

    
    public Node() {
        this.val = false;
        this.isLeaf = false;
        this.topLeft = null;
        this.topRight = null;
        this.bottomLeft = null;
        this.bottomRight = null;
    }
    
    public Node(boolean val, boolean isLeaf) {
        this.val = val;
        this.isLeaf = isLeaf;
        this.topLeft = null;
        this.topRight = null;
        this.bottomLeft = null;
        this.bottomRight = null;
    }
    
    public Node(boolean val, boolean isLeaf, Node topLeft, Node topRight, Node bottomLeft, Node bottomRight) {
        this.val = val;
        this.isLeaf = isLeaf;
        this.topLeft = topLeft;
        this.topRight = topRight;
        this.bottomLeft = bottomLeft;
        this.bottomRight = bottomRight;
    }
}
*/


class Solution {

    public Node construct(int[][] grid) {
        int n = grid.length;
        int[][] prefix = new int[n + 1][n + 1];

        // Build 2D Prefix Sum
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                prefix[i + 1][j + 1] =
                    grid[i][j]
                    + prefix[i][j + 1]
                    + prefix[i + 1][j]
                    - prefix[i][j];
            }
        }

        return build(grid, prefix, 0, 0, n);
    }

    private Node build(int[][] grid, int[][] prefix,
                       int r, int c, int size) {

        int sum = prefix[r + size][c + size]
                - prefix[r][c + size]
                - prefix[r + size][c]
                + prefix[r][c];

        // If all cells are 0 or all cells are 1
        if (sum == 0 || sum == size * size) {
            return new Node(sum == 1 * size * size,
                            true, null, null, null, null);
        }

        int half = size / 2;

        Node topLeft = build(grid, prefix, r, c, half);
        Node topRight = build(grid, prefix, r, c + half, half);
        Node bottomLeft = build(grid, prefix, r + half, c, half);
        Node bottomRight = build(grid, prefix,
                                 r + half, c + half, half);

        return new Node(false, false,
                        topLeft, topRight,
                        bottomLeft, bottomRight);
    }
}
