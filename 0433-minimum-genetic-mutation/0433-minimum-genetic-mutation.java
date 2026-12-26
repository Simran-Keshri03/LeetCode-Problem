
import java.util.*;

class Solution {
    public int minMutation(String startGene, String endGene, String[] bank) {

        Set<String> set = new HashSet<>(Arrays.asList(bank));

        if (!set.contains(endGene)) {
            return -1;
        }

        char[] genes = {'A', 'C', 'G', 'T'};

        Queue<String> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        queue.offer(startGene);
        visited.add(startGene);

        int steps = 0;

        while (!queue.isEmpty()) {

            int size = queue.size();

            while (size-- > 0) {

                String curr = queue.poll();

                if (curr.equals(endGene)) {
                    return steps;
                }

                char[] arr = curr.toCharArray();

                for (int i = 0; i < arr.length; i++) {

                    char original = arr[i];

                    for (char gene : genes) {

                        if (gene == original) {
                            continue;
                        }

                        arr[i] = gene;
                        String next = new String(arr);

                        if (set.contains(next) && !visited.contains(next)) {
                            visited.add(next);
                            queue.offer(next);
                        }
                    }

                    arr[i] = original;
                }
            }

            steps++;
        }

        return -1;
    }
}
