class Solution {
    Map<Integer, List<Integer>> adjList = new HashMap<>();
    Set<Integer> visited  = new HashSet<>();

    public int countComponents(int n, int[][] edges) {
        initAdjList(n, edges);

        int count = 0;

        for (int i = 0; i < n; i++) {
            if (!visited.contains(i)) {
                count++;
                dfs(i);
            }
        }

        return count;
    }

    private void initAdjList(int n, int[][] edges) {
        for (int i = 0; i < n; i++) {
            adjList.put(i, new ArrayList<>());
        }

        for (int[] edge : edges) {
            adjList.get(edge[0]).add(edge[1]);
            adjList.get(edge[1]).add(edge[0]);
        }
    }

    private void dfs(int curr) {
        visited.add(curr);

        for (int neighbor : adjList.get(curr)) {
            if (!visited.contains(neighbor)) {
                dfs(neighbor);
            }
        }
    }
}