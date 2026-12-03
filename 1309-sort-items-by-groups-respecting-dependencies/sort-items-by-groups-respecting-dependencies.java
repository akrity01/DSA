
import java.util.*;

class Solution {

    public int[] sortItems(
        int n,
        int m,
        int[] group,
        List<List<Integer>> beforeItems
    ) {

        // Assign unique groups to ungrouped items
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        int totalGroups = m;

        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < totalGroups; i++) {
            groupGraph.add(new ArrayList<>());
        }

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[totalGroups];

        // Build graphs
        for (int i = 0; i < n; i++) {

            for (int prev : beforeItems.get(i)) {

                itemGraph.get(prev).add(i);
                itemIndegree[i]++;

                if (group[prev] != group[i]) {

                    groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Topological sort of items
        List<Integer> itemOrder =
            topologicalSort(itemGraph, itemIndegree);

        if (itemOrder.size() != n) {
            return new int[0];
        }

        // Topological sort of groups
        List<Integer> groupOrder =
            topologicalSort(groupGraph, groupIndegree);

        if (groupOrder.size() != totalGroups) {
            return new int[0];
        }

        // Group items according to their group IDs
        List<List<Integer>> itemsInGroup = new ArrayList<>();

        for (int i = 0; i < totalGroups; i++) {
            itemsInGroup.add(new ArrayList<>());
        }

        for (int item : itemOrder) {
            itemsInGroup.get(group[item]).add(item);
        }

        // Construct final answer
        List<Integer> result = new ArrayList<>();

        for (int groupId : groupOrder) {
            result.addAll(itemsInGroup.get(groupId));
        }

        // Convert List<Integer> to int[]
        int[] answer = new int[result.size()];

        for (int i = 0; i < result.size(); i++) {
            answer[i] = result.get(i);
        }

        return answer;
    }

    private List<Integer> topologicalSort(
        List<List<Integer>> graph,
        int[] indegree
    ) {

        int n = graph.size();

        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>();

        while (!queue.isEmpty()) {

            int node = queue.poll();
            order.add(node);

            for (int neighbour : graph.get(node)) {

                indegree[neighbour]--;

                if (indegree[neighbour] == 0) {
                    queue.offer(neighbour);
                }
            }
        }

        return order;
    }
}
