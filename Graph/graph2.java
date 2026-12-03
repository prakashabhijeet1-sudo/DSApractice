
package Graph;

import java.util.*;

public class graph2 {

    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {

        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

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

        List<Integer> groupOrder =
            topoSort(groupGraph, groupIndegree, m);

        if (groupOrder.size() != m) {
            return new int[0];
        }

        List<Integer> itemOrder =
            topoSort(itemGraph, itemIndegree, n);

        if (itemOrder.size() != n) {
            return new int[0];
        }

        List<List<Integer>> sortedGroups = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            sortedGroups.add(new ArrayList<>());
        }

        for (int item : itemOrder) {
            sortedGroups.get(group[item]).add(item);
        }

        int[] result = new int[n];
        int index = 0;

        for (int g : groupOrder) {
            for (int item : sortedGroups.get(g)) {
                result[index++] = item;
            }
        }

        return result;
    }

    private List<Integer> topoSort(
        List<List<Integer>> graph, int[] indegree, int size) {

        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0; i < size; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>();

        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);

            for (int next : graph.get(node)) {
                indegree[next]--;

                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return order;
    }

    public static void main(String[] args) {

        graph2 obj = new graph2();

        int n = 8;
        int m = 2;

        int[] group = {-1, -1, 1, 0, 0, 1, 0, -1};

        List<List<Integer>> beforeItems = new ArrayList<>();

        int[][] data = {
            {},
            {6},
            {5},
            {6},
            {3, 6},
            {},
            {},
            {}
        };

        for (int[] arr : data) {
            List<Integer> list = new ArrayList<>();

            for (int x : arr) {
                list.add(x);
            }

            beforeItems.add(list);
        }

        int[] result = obj.sortItems(n, m, group, beforeItems);

        System.out.println(Arrays.toString(result));
    }
}
