class Solution {
    private Map<Integer, List<Integer>> preMap = new HashMap<>();
    private int[] colors;

    public boolean canFinish(int numCourses, int[][] prerequisites) {
        init(prerequisites, numCourses);

        for (int i = 0; i < numCourses; i++) {
            if(!dfs(i)){
                return false;
            }
        }

        return true;
    }

    private void init(int[][] prerequisites, int numCourses){
        colors = new int[numCourses];

        for (int[] i : prerequisites){
            int from = i[0];
            int preReq = i[1];

            if (!preMap.containsKey(from)){
                List<Integer> list = new ArrayList<>();
                list.add(preReq);

                preMap.put(from, list);
                continue;
            }

            preMap.get(from).add(preReq);
        }
    }

    private boolean dfs (int from){
        if (colors[from] == 1){
            return false;
        }
        if (colors[from] == 2){
            return true;
        }

        colors[from] = 1;

        List<Integer> preReq = preMap.getOrDefault(from, Collections.emptyList());

        for (int i : preReq){
            if(!dfs(i)){
                return false;
            }
        }

        colors[from] = 2;
        return true;
    }
}

