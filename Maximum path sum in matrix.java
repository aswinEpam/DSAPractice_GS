class Solution {
    private int solve(int[][] mem, int[][] mat, int i, int j) {
        if(i >= mat.length || j >= mat[0].length || i < 0 || j < 0) {
            return 0;
        }
        if(mem[i][j] != -1) {
            return mem[i][j];
        }
        int down = solve(mem, mat, i + 1, j);
        int diagonalLeft = solve(mem, mat, i + 1, j - 1);
        int diagonalRight = solve(mem, mat, i + 1, j + 1);
        int startNext = 0;
        if(i == 0) {
            startNext = solve(mem, mat, i, j + 1);
        }
        return mem[i][j] = Math.max(startNext, 
        mat[i][j] + Math.max(down, Math.max(diagonalLeft, diagonalRight)));
    }
    public int maximumPath(int[][] mat) {
        // code here
        int[][] mem = new int[mat.length + 1][mat[0].length + 1];
        for(int i = 0; i <= mat.length; i++) {
            Arrays.fill(mem[i], -1);
        }
        return solve(mem, mat, 0, 0);
    }
}