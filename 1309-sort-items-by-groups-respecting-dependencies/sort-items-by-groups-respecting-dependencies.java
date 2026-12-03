
import java.util.*;

class Solution {

    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {

        // Step 1: Assign unique groups to ungrouped items
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m;
                m++;
            }
        }

        // Step 2: Create two graphs
        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
        }

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];

        // Step 3: Build dependencies
        for (int i = 0; i < n; i++) {

            for (int prev : beforeItems.get(i)) {

                if (group[i] == group[prev]) {

                    itemGraph.get(prev).add(i);
                    itemIndegree[i]++;

                } else {

                    groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;

                }
            }
        }

        // Step 4: Topological sorting
        List<Integer> itemOrder = topoSort(itemGraph, itemIndegree);

        List<Integer> groupOrder = topoSort(groupGraph, groupIndegree);

        if (itemOrder.size() != n || groupOrder.size() != m) {
            return new int[0];
        }

        // Step 5: Store items group-wise
        List<List<Integer>> orderedGroups = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            orderedGroups.add(new ArrayList<>());
        }

        for (int item : itemOrder) {
            orderedGroups.get(group[item]).add(item);
        }

        // Step 6: Build final answer
        int[] answer = new int[n];
        int index = 0;

        for (int g : groupOrder) {

            for (int item : orderedGroups.get(g)) {
                answer[index++] = item;
            }
        }

        return answer;
    }

    // Kahn's Algorithm (BFS)
    private List<Integer> topoSort(
            List<List<Integer>> graph,
            int[] indegree) {

        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> result = new ArrayList<>();

        while (!queue.isEmpty()) {

            int node = queue.poll();
            result.add(node);

            for (int nei : graph.get(node)) {

                indegree[nei]--;

                if (indegree[nei] == 0) {
                    queue.offer(nei);
                }
            }
        }

        return result;
    }
}
