class Solution {
    private record Index(int i, int j) {}
    private int solve(HashMap<Index, Integer> mem, int i, int j, String s) {
        if(i < 0 || j < 0) return 0;
        Index ix = new Index(i, j);
        if(mem.containsKey(ix)) return mem.get(ix);
        if(s.charAt(i) == s.charAt(j) && i != j) {
            mem.put(ix, 1 + solve(mem, i - 1, j - 1, s));
        } else {
            int iAns = solve(mem, i - 1, j, s);
            int jAns = solve(mem, i, j - 1, s);
            mem.put(ix, Math.max(iAns, jAns));
        }
        return mem.get(ix);
    }
    public int longestRepeatingSubseq(String s) {
        // code here
        // HashMap<Index, Integer> mem = new HashMap<>();
        int[][] mem = new int[s.length() + 1][s.length() + 1];
        for(int i = 1; i <= s.length(); i++) {
            for(int j = 1; j <= s.length(); j++) {
                if(s.charAt(i - 1) == s.charAt(j - 1) && i != j) {
                    mem[i][j] = 1 + mem[i - 1][j - 1];
                } else {
                    mem[i][j] = Math.max(mem[i - 1][j], mem[i][j - 1]);
                }
            }
        }
        return mem[s.length()][s.length()];
    }
}