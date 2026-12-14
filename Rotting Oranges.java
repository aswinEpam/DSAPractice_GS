import java.io.*;
import java.util.*;

public class Solution {

    /**
     * Returns the minimum minutes until no fresh orange (1) remains, or -1 if impossible.
     * 0 = empty, 1 = fresh, 2 = rotten. Rot spreads up/down/left/right each minute.
     * Example: orangesRotting([[2,1,1],[1,1,0],[0,1,1]]) -> 4
     */
    public static int orangesRotting(int[][] grid) {
        // TODO: Implement
        record Element(int i, int j, int mins) {}
        Queue<Element> q = new LinkedList<>();
        int maxMins = 0;
        int rottenOranges = 0;
        for(int i = 0; i < grid.length; i++) {
            for(int j = 0; j < grid[0].length; j++) {
                if(grid[i][j] != 0) {
                    rottenOranges++;
                }
                if(grid[i][j] == 2) {
                    q.offer(new Element(i, j, 0));
                }
            }
        }
        
        while(q.size() > 0) {
            Element rottenOrange = q.poll();
            int i = rottenOrange.i;
            int j = rottenOrange.j;
            int mins = rottenOrange.mins;
            rottenOranges--;
//             System.out.println(mins);
            maxMins = Math.max(mins, maxMins);
            if(i + 1 < grid.length && grid[i + 1][j] == 1) {
                grid[i + 1][j] = 2;
                q.offer(new Element(i + 1, j, mins + 1));
            }
            if(i - 1 >= 0 && grid[i - 1][j] == 1) {
                grid[i - 1][j] = 2;
                q.offer(new Element(i - 1, j, mins + 1));
                
            }
            if(j + 1 < grid[0].length && grid[i][j + 1] == 1) {
                grid[i][j + 1] = 2;
                q.offer(new Element(i, j + 1, mins + 1));
            }
            if(j - 1 >= 0 && grid[i][j - 1] == 1) {
                grid[i][j - 1] = 2;
                q.offer(new Element(i, j - 1, mins + 1));
                
            }
        }
//         System.out.println(rottenOranges);
        return rottenOranges == 0 ? maxMins : -1;
    }

    /**
     * Returns true if all tests pass. Add your own tests here!
     */
    public static boolean doTestsPass() {
        boolean result = true;
        result &= orangesRotting(new int[][]{{2, 1, 1}, {1, 1, 0}, {0, 1, 1}}) == 4;
        result &= orangesRotting(new int[][]{{0, 2}}) == 0;
        // TODO: add more tests (no rotten orange, unreachable orange, two sources ...)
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
