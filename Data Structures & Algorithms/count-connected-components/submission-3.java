class Solution {
    Map<Integer, Integer> parents = new HashMap<>();

    public int countComponents(int n, int[][] edges) {
        int count = n;

        initDsu(n);

        for (int[] edge : edges) {
            if (find(edge[0]) == find(edge[1])) {
                continue;
            }

            union(edge[0], edge[1]);
            count--;
        }

        return count;
    }

    private void initDsu(int n){
        for (int i = 0; i < n; i++){
            parents.put(i, i);
        }
    }

    private int find(int x){
        if (parents.get(x) != x){
            parents.put(x, find(parents.get(x)));
        }

        return parents.get(x);
    }

    private void union(int x, int y){
        parents.put(find(x), find(y));
    }
}