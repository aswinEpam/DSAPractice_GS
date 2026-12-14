import java.io.*;
import java.util.*;

public class Solution {

    /**
     * Returns the area (number of cells) of the largest island of 1s; 0 if there is no land.
     * Cells connect only up/down/left/right.
     * Example: maxAreaOfIsland([[1,1,0,0],[1,0,0,1],[0,0,1,1],[0,0,0,1]]) -> 4
     */
    private static int size;
    private static void markIsland(int[][] grid, int i, int j) {
        size++;
        grid[i][j] = 2;
        if(i + 1 < grid.length && grid[i + 1][j] == 1) {
            markIsland(grid, i + 1, j);
        }
        if(i - 1 >= 0 && grid[i - 1][j] == 1) {
            markIsland(grid, i - 1, j);
        }
        if(j + 1 < grid[0].length && grid[i][j + 1] == 1) {
            markIsland(grid, i, j + 1);
        }
        if(j - 1 >= 0 && grid[i][j - 1] == 1) {
            markIsland(grid, i, j - 1);
        }
    }
    public static int maxAreaOfIsland(int[][] grid) {
        // TODO: Implement
        int maxSize = 0;
        for(int i = 0; i < grid.length; i++) {
            for(int j = 0; j < grid[0].length; j++) {
                if(grid[i][j] == 1) {
                    size = 0;
                    markIsland(grid, i, j);
                }
                maxSize = Math.max(maxSize, size);
            }
        }
//         for(int i = 0; i < grid.length; i++) {
//             for(int j = 0; j < grid[0].length; j++) {
//                 System.out.print(grid[i][j] + "\t");    
//             }
//             System.out.println();
//         }
//         System.out.println(maxSize);
        size = 0;
        return maxSize;
    }

    /**
     * Returns true if all tests pass. Add your own tests here!
     */
    public static boolean doTestsPass() {
        boolean result = true;
        result &= maxAreaOfIsland(new int[][]{{1, 1, 0, 0}, {1, 0, 0, 1}, {0, 0, 1, 1}, {0, 0, 0, 1}}) == 4;
        result &= maxAreaOfIsland(new int[][]{{0, 0}}) == 0;
        result &= maxAreaOfIsland(new int[][]{{1, 0}, {0, 1}}) == 1;
        // TODO: add more tests (diagonals, all land, single row/column ...)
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
