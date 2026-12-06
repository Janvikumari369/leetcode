import java.util.*;

class Solution {
    Map<Integer, Stack<Integer>> graph = new HashMap<>();
    List<Integer> result = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Integer> degree = new HashMap<>();

        // Build graph and calculate in-degree/out-degree difference
        for (int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];

            graph.putIfAbsent(u, new Stack<>());
            graph.get(u).push(v);

            degree.put(u, degree.getOrDefault(u, 0) + 1);
            degree.put(v, degree.getOrDefault(v, 0) - 1);
        }

        // Find starting node
        int start = pairs[0][0];

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        // Find Eulerian path
        dfs(start);

        Collections.reverse(result);

        int[][] answer = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {
            answer[i][0] = result.get(i);
            answer[i][1] = result.get(i + 1);
        }

        return answer;
    }

    private void dfs(int node) {
        Stack<Integer> stack = graph.get(node);

        while (stack != null && !stack.isEmpty()) {
            int next = stack.pop();
            dfs(next);
        }

        result.add(node);
    }
}