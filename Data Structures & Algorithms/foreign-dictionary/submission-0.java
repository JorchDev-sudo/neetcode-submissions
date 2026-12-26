class Solution {
    Map<Character, Set<Character>> adj = new HashMap<>();
    Map<Character, Boolean> visited = new HashMap<>();

    List<Character> result = new ArrayList<>();
    StringBuilder sb = new StringBuilder();

    public String foreignDictionary(String[] words) {
        init(words);

        for (int i = 0; i < words.length - 1; i++) {
            String w1 = words[i];
            String w2 = words[i+1];

            String min;
            if (Math.min(w1.length(), w2.length()) == w1.length()) {
                min = w1;
            } else {
                min = w2;
            }
            //If w1 is larger than w2 and w2 is a prefix of w1, like w1="abc" w2="ab" return ""
            if (w1.length() > w2.length() && w1.startsWith(w2)) {
                return "";
            }

            for (int j = 0; j < min.length(); j++) {
               char c1 = w1.charAt(j);
               char c2 = w2.charAt(j);

               if (c1 != c2){
                   if (adj.containsKey(c1)) {
                       adj.get(c1).add(c2);
                   }else{
                       Set<Character> set = new HashSet<>();
                       set.add(c2);

                       adj.put(c1, set);
                   }

                   break;
               }
            }
        }

        for (Character c : adj.keySet()) {
            if (dfs(c)) return "";
        }

        Collections.reverse(result);

        for (Character c : result) {
            sb.append(c);
        }

        return sb.toString();
    }

    private void init(String[] words) {
        for (String w : words) {
            for (Character c : w.toCharArray()) {
                if (!adj.containsKey(c)) {
                    Set<Character> set = new HashSet<>();

                    adj.put(c, set);
                }
            }
        }
    }

    private boolean dfs (Character c){
        if (visited.containsKey(c)){
            return visited.get(c);
        }

        visited.put(c, true);
        for (Character ch : adj.getOrDefault(c, Set.of())) {
            if (dfs(ch)) return true;
        }

        visited.put(c, false);
        result.add(c);

        return false;
    }
}
