// Approach: Hierholzer's Algorithm (DFS) to find an Eulerian path in a directed graph.
    // Time Complexity: O(N) | Space Complexity: O(N), where N is the number of pairs.
import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Stack<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> degree = new HashMap<>();

        for (int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];

            graph.computeIfAbsent(u, k -> new Stack<>()).push(v);

            degree.put(u, degree.getOrDefault(u, 0) + 1);
            degree.put(v, degree.getOrDefault(v, 0) - 1);
        }

        int start = pairs[0][0];

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        List<Integer> path = new ArrayList<>();

        dfs(start, graph, path);

        Collections.reverse(path);

        int[][] result = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {
            result[i][0] = path.get(i);
            result[i][1] = path.get(i + 1);
        }

        return result;
    }

    private void dfs(int node, Map<Integer, Stack<Integer>> graph,
                     List<Integer> path) {

        Stack<Integer> neighbors = graph.get(node);

        while (neighbors != null && !neighbors.isEmpty()) {
            int next = neighbors.pop();
            dfs(next, graph, path);
        }

        path.add(node);
    }
}
