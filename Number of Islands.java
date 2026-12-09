import java.io.*;
import java.util.*;

public class Solution {

    /**
     * Counts islands in a grid of 1s (land) and 0s (water).
     * Cells connect horizontally or vertically (not diagonally).
     * Example:
     *   11000
     *   11000
     *   00100
     *   00011   -> 3
     */
    private static void markIsland(int[][] grid, int i, int j) {
        if(i + 1 < grid.length && grid[i + 1][j] == 1) {
            grid[i + 1][j] = 2;
            markIsland(grid, i + 1, j);
        }
        if(i - 1 >= 0 && grid[i - 1][j] == 1) {
            grid[i - 1][j] = 2;
            markIsland(grid, i - 1, j);
        }
        if(j + 1 < grid[0].length && grid[i][j + 1] == 1) {
            grid[i][j + 1] = 2;
            markIsland(grid, i, j + 1);
        }
        if(j - 1 >= 0 && grid[i][j - 1] == 1) {
            grid[i][j - 1] = 2;
            markIsland(grid, i, j - 1);
        }
    }
    public static int numIslands(int[][] grid) {
        // TODO: Implement
        if(grid == null || grid.length == 0) {
            return 0;
        }
        int numIslands = 0;
        for(int i = 0; i < grid.length; i++) {
            for(int j = 0; j < grid[0].length; j++) {
                if(grid[i][j] == 1) {
                    numIslands++;
                    grid[i][j] = 2;
                    markIsland(grid, i, j);
                }
            }
        }
        
        return numIslands;
        
    }

    /**
     * Returns true if all tests pass. Add your own tests here!
     */
    public static boolean doTestsPass() {
        boolean result = true;
        result &= numIslands(new int[][]{
            {1, 1, 1, 1, 0},
            {1, 1, 0, 1, 0},
            {1, 1, 0, 0, 0},
            {0, 0, 0, 0, 0}
        }) == 1;
        result &= numIslands(new int[][]{
            {1, 1, 0, 0, 0},
            {1, 1, 0, 0, 0},
            {0, 0, 1, 0, 0},
            {0, 0, 0, 1, 1}
        }) == 3;
        // TODO: add more tests (empty grid, all water, diagonal cells ...)
        return result;
    }

    public static void main(String[] args) {
        if (doTestsPass()) {
            System.out.println("All tests pass");
        } else {
            System.out.println("There are test failures");
        }
    }
}
