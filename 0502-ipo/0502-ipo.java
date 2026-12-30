
import java.util.*;

class Solution {
    public int findMaximizedCapital(int k, int w,
                                    int[] profits, int[] capital) {

        // Min heap: projects sorted by required capital
        PriorityQueue<int[]> minHeap =
            new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));

        // Max heap: projects sorted by profit
        PriorityQueue<Integer> maxHeap =
            new PriorityQueue<>(Collections.reverseOrder());

        // Store capital and profit together
        for (int i = 0; i < profits.length; i++) {
            minHeap.offer(new int[]{capital[i], profits[i]});
        }

        // Select at most k projects
        for (int i = 0; i < k; i++) {

            // Add all affordable projects
            while (!minHeap.isEmpty() &&
                   minHeap.peek()[0] <= w) {

                maxHeap.offer(minHeap.poll()[1]);
            }

            // No project is affordable
            if (maxHeap.isEmpty()) {
                break;
            }

            // Select maximum profit
            w += maxHeap.poll();
        }

        return w;
    }
}
