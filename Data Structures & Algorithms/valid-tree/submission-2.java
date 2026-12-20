class Solution {
    Map<Integer, List<Integer>> adjList = new HashMap<>();
    Set<Integer> visited  = new HashSet<>();

    public boolean validTree(int n, int[][] edges) {
        if (edges.length == 0 && n == 1) return true;
        initAdjList(n, edges);

        if (!dfs(-1, 0)) return false;

        return visited.size() == n;
    }

    private void initAdjList(int n, int[][] edges){
        for (int i = 0; i < n; i++){
            adjList.put(i, new ArrayList<>());
        }

        for(int[] i : edges) {
            adjList.get(i[0]).add(i[1]);
            adjList.get(i[1]).add(i[0]);
        }
    }

    private boolean dfs(int prev, int curr){
        visited.add(curr);

        for (int i : adjList.get(curr)){
            if (i == prev) continue;
            
            if(visited.contains(i)){
                return false;
            }

            if(!dfs(curr, i)) return false;
        }

        return true;
    }
}