
import java.util.Arrays;

class Solution {
    public int findMinArrowShots(int[][] points) {

        if (points.length == 0) {
            return 0;
        }

        // Sort balloons by ending position
        Arrays.sort(points, (a, b) ->
            Integer.compare(a[1], b[1]));

        int arrows = 1;
        long lastArrow = points[0][1];

        for (int i = 1; i < points.length; i++) {

            // If balloon starts after last arrow,
            // we need another arrow
            if (points[i][0] > lastArrow) {
                arrows++;
                lastArrow = points[i][1];
            }
        }

        return arrows;
    }
}
