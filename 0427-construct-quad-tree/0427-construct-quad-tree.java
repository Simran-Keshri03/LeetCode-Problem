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
        return solve(grid, 0, 0, grid.length);
    }

    private Node solve(int[][] grid, int r, int c, int n) {

        int val = grid[r][c];
        boolean same = true;

        // Check whether current region is uniform
        for (int i = r; i < r + n && same; i++) {
            for (int j = c; j < c + n; j++) {
                if (grid[i][j] != val) {
                    same = false;
                    break;
                }
            }
        }

        // Leaf node
        if (same) {
            return new Node(val == 1, true,
                            null, null, null, null);
        }

        int half = n / 2;

        Node topLeft = solve(grid, r, c, half);
        Node topRight = solve(grid, r, c + half, half);
        Node bottomLeft = solve(grid, r + half, c, half);
        Node bottomRight = solve(grid, r + half, c + half, half);

        return new Node(false, false,
                        topLeft, topRight,
                        bottomLeft, bottomRight);
    }
}
