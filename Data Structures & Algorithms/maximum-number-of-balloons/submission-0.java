class Solution {
    public int maxNumberOfBalloons(String text) {
        int b = 0, a = 0, l = 0, o = 0, n = 0;

        // Count occurrences of the relevant characters
        for (char c : text.toCharArray()) {
            switch (c) {
                case 'b': b++; break;
                case 'a': a++; break;
                case 'l': l++; break;
                case 'o': o++; break;
                case 'n': n++; break;
            }
        }
    

        // 'l' and 'o' are needed twice per "balloon"
        l /= 2;
        o /= 2;

        // The minimum count determines the maximum number of complete words
        return Math.min(b, Math.min(a, Math.min(l, Math.min(o, n))));
    }
}