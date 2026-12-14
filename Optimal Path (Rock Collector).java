import java.io.*;
import java.util.*;

/*
 * Instructions to candidate.
 *  1) You are an avid rock collector who lives in southern California.
 *     Some rare and desirable rocks just became available in New York,
 *     so you are planning a cross-country road trip.
 *     There are several other rare rocks that you could pick up along the way.
 *     You have been given a grid filled with numbers, representing the
 *     number of rare rocks available in various cities across the country.
 *     Your objective is to find the optimal path from SoCal to New York
 *     that would allow you to accumulate the most rocks along the way.
 *     Note: You can only travel either north (up) or east (right).
 *  2) Consider adding some additional tests in doTestsPass().
 *  3) Implement optimalPath() correctly.
 *  4) Here is an example:
 *     {{0,0,0,0,5},  New York (finish)
 *      {0,1,1,1,0},
 *      {2,0,0,0,0}}
 *     SoCal (start)
 *     The total for this example would be 10 (2+0+1+1+1+0+5).
 */
public class Solution {

    /**
     * Find the optimal path.
     */
    private static record Index(int i, int j) {}
    private static int solve(HashMap<Index, Integer> mem, int[][] grid, int i, int j) {
        if(i < 0 || j >= grid[0].length) {
            return 0;
        }
        Index ix = new Index(i, j);
        if(mem.containsKey(ix)) return mem.get(new Index(i, j));
        mem.put(ix, grid[i][j] + Math.max(solve(mem, grid, i - 1, j), 
                                          solve(mem, grid, i, j + 1)));
        return mem.get(ix);
    }
    
    public static int optimalPath(int[][] grid) {
        // TODO: Implement optimalPath
        HashMap<Index, Integer> mem = new HashMap<>();
        return solve(mem, grid, grid.length - 1, 0);
    }

    /**
     * Returns true if the tests pass. Otherwise, returns false.
     */
    public static boolean doTestsPass() {
        boolean result = true;

        // Base test case
        result &= optimalPath(new int[][]{
            {0, 0, 0, 0, 5},
            {0, 1, 1, 1, 0},
            {2, 0, 0, 0, 0}
        }) == 10;

        return result;
    }

    /**
     * Execution entry point.
     */
    public static void main(String[] args) {
        if (doTestsPass()) {
            System.out.println("All tests pass");
        } else {
            System.out.println("Tests fail.");
        }
    }
}
