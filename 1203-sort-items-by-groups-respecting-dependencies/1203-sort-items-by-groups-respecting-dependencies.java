import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

class Solution {
    private List<Integer> topoSort(List<List<Integer>> adj, int[] indegree) {
        int size = adj.size();
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < size; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }
        List<Integer> order = new ArrayList<>(size);
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            order.add(curr);
            for (int nxt : adj.get(curr)) {
                if (--indegree[nxt] == 0) {
                    queue.offer(nxt);
                }
            }
        }
        return order.size() == size ? order : new ArrayList<>();
    }

    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int nextGroupId = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = nextGroupId++;
            }
        }

        List<List<Integer>> itemAdj = new ArrayList<>(n);
        int[] itemIndegree = new int[n];
        for (int i = 0; i < n; i++) {
            itemAdj.add(new ArrayList<>());
        }

        List<List<Integer>> groupAdj = new ArrayList<>(nextGroupId);
        int[] groupIndegree = new int[nextGroupId];
        for (int i = 0; i < nextGroupId; i++) {
            groupAdj.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            int toGroup = group[i];
            for (int prev : beforeItems.get(i)) {
                itemAdj.get(prev).add(i);
                itemIndegree[i]++;

                int fromGroup = group[prev];
                if (fromGroup != toGroup) {
                    groupAdj.get(fromGroup).add(toGroup);
                    groupIndegree[toGroup]++;
                }
            }
        }

        List<Integer> itemOrder = topoSort(itemAdj, itemIndegree);
        if (itemOrder.isEmpty()) {
            return new int[0];
        }

        List<Integer> groupOrder = topoSort(groupAdj, groupIndegree);
        if (groupOrder.isEmpty()) {
            return new int[0];
        }

        List<List<Integer>> groupedItems = new ArrayList<>(nextGroupId);
        for (int i = 0; i < nextGroupId; i++) {
            groupedItems.add(new ArrayList<>());
        }
        for (int item : itemOrder) {
            groupedItems.get(group[item]).add(item);
        }

        int[] ans = new int[n];
        int idx = 0;
        for (int g : groupOrder) {
            for (int item : groupedItems.get(g)) {
                ans[idx++] = item;
            }
        }
        return ans;
    }
}