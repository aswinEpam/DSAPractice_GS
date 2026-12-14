import java.io.*;
import java.util.*;

public class Solution {

    /**
     * Merges overlapping or touching intervals. Output order does not matter.
     * Example: mergeIntervals([[1,3],[2,6],[8,10]]) -> [[1,6],[8,10]]
     */
    private static boolean isOverlapping(int[] int1, int[] int2) {
        int s1 = int1[0];
        int e1 = int1[1];
        int s2 = int2[0];
        int e2 = int2[1];
        
//         System.out.println(s1 + " " + e1 + "\t" + s2 + " " + e2);
        
        return (s2 <= e1);
        
        
    }
    public static int[][] mergeIntervals(int[][] intervals) {
        // TODO: Implement
        if(intervals == null || intervals.length == 0) {
            return new int[0][0];
        }
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        int[] referenceInterval = intervals[0];
        List<int[]> intervalsMerged = new ArrayList<>();
        for(int i = 1; i < intervals.length; i++) {
            int[] currentInterval = intervals[i];
            if(isOverlapping(referenceInterval, currentInterval)) {
                referenceInterval[1] = Math.max(referenceInterval[1], currentInterval[1]);
            } else {
                intervalsMerged.add(referenceInterval);
                referenceInterval = intervals[i];
            }
        }
        intervalsMerged.add(referenceInterval);
        int[][] returnArray = new int[intervalsMerged.size()][2];
        for(int i = 0; i < intervalsMerged.size(); i++) {
            returnArray[i] = intervalsMerged.get(i);
        }
        return returnArray;
    }

    /**
     * Returns true if all tests pass. Add your own tests here!
     */
    public static boolean doTestsPass() {
        boolean result = true;
        int[][] r = mergeIntervals(new int[][]{{1, 3}, {2, 6}, {8, 10}});
        result &= r.length == 2 && r[0][0] == 1 && r[0][1] == 6 && r[1][0] == 8 && r[1][1] == 10;
        // TODO: add more tests (touching, unsorted, empty ...)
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
