
import java.util.*;

class Solution {

    int[] parent;

    public int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    public void union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);

        if (rootA != rootB) {
            parent[rootA] = rootB;
        }
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {

        int n = s.length();
        parent = new int[n];

        // Initialize DSU
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // Connect indices
        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }

        // Group characters by connected component
        Map<Integer, List<Character>> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int root = find(i);
            map.putIfAbsent(root, new ArrayList<>());
            map.get(root).add(s.charAt(i));
        }

        // Sort characters in each group
        for (List<Character> chars : map.values()) {
            Collections.sort(chars);
        }

        // Reconstruct smallest string
        Map<Integer, Integer> index = new HashMap<>();
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < n; i++) {
            int root = find(i);
            int pos = index.getOrDefault(root, 0);

            result.append(map.get(root).get(pos));
            index.put(root, pos + 1);
        }

        return result.toString();
    }
}
