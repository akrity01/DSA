
import java.util.*;

class Solution {

    public int[][] validArrangement(int[][] pairs) {

        // Step 1: Create adjacency list
        Map<Integer, List<Integer>> graph = new HashMap<>();

        // Step 2: Store indegree and outdegree
        Map<Integer, Integer> inDegree = new HashMap<>();
        Map<Integer, Integer> outDegree = new HashMap<>();

        for (int[] pair : pairs) {

            int u = pair[0];
            int v = pair[1];

            graph.computeIfAbsent(u, k -> new ArrayList<>()).add(v);

            outDegree.put(u, outDegree.getOrDefault(u, 0) + 1);
            inDegree.put(v, inDegree.getOrDefault(v, 0) + 1);
        }

        // Step 3: Find starting node
        int start = pairs[0][0];

        for (int node : outDegree.keySet()) {

            int out = outDegree.getOrDefault(node, 0);
            int in = inDegree.getOrDefault(node, 0);

            if (out - in == 1) {
                start = node;
                break;
            }
        }

        // Step 4: Perform Hierholzer's DFS
        List<Integer> path = new ArrayList<>();

        Stack<Integer> stack = new Stack<>();
        stack.push(start);

        while (!stack.isEmpty()) {

            int node = stack.peek();

            if (graph.containsKey(node) && !graph.get(node).isEmpty()) {

                int next = graph.get(node).remove(graph.get(node).size() - 1);

                stack.push(next);

            } else {

                path.add(stack.pop());
            }
        }

        // Step 5: Reverse the path
        Collections.reverse(path);

        // Step 6: Convert path into pairs
        int[][] result = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {

            result[i][0] = path.get(i);
            result[i][1] = path.get(i + 1);
        }

        return result;
    }
}
