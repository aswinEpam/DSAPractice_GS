import java.io.*;
import java.util.*;

public class Solution {

    /**
     * passed[i] is true if build i succeeded. Once a build fails, all later builds fail too.
     * Returns the index of the first failing build, or -1 if none failed. Target: O(log n).
     * Example: [true, true, false, false] -> 2
     */
    public static int firstFailing(boolean[] passed) {
        // TODO: Implement
        int potentialAns = -1;
        int low = 0, high = passed.length - 1;
        while(low <= high) {
            int mid = low + (high - low) / 2;
            if(passed[mid] == false) {
                potentialAns = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return potentialAns;
    }

    /**
     * Returns true if all tests pass. Add your own tests here!
     */
    public static boolean doTestsPass() {
        boolean result = true;
        result &= firstFailing(new boolean[]{true, true, false, false}) == 2;
        result &= firstFailing(new boolean[]{true, true}) == -1;
        // TODO: add more tests (empty, all fail, single element ...)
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
