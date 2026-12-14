import java.io.*;
import java.util.*;

public class Solution {

    /**
     * Returns true if the last platform can be reached from the first.
     * Example: canReachEnd([2, 3, 1, 1, 4]) -> true
     */
    public static boolean canReachEnd(int[] jumps) {
        // TODO: Implement
        int required = 1;
        if(jumps.length == 1) return true;
        for(int i = jumps.length - 2; i >= 0; i--) {
            if(jumps[i] < required) {
                required++;
            } else {
                required = 1;
            }
        }
        return jumps[0] >= required;
    }

    /**
     * Returns true if all tests pass. Add your own tests here!
     */
    public static boolean doTestsPass() {
        boolean result = true;
        result &= canReachEnd(new int[]{2, 3, 1, 1, 4});
        result &= !canReachEnd(new int[]{3, 2, 1, 0, 4});
        // TODO: add more tests (single platform, zero in the middle ...)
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
