import java.io.*;
import java.util.*;

public class Solution {

    /**
     * Returns the largest area formed by two walls: min(height) * distance.
     * Example: maxArea([1,8,6,2,5,4,8,3,7]) -> 49
     */
    public static int maxArea(int[] height) {
        // TODO: Implement
        int result = 0;
        int l = 0, r = height.length - 1;
        while(l <= r) {
            int currentArea = (r - l) * Math.min(height[l], height[r]);
            result = Math.max(result, currentArea);
            if(height[l] < height[r]) {
                l++;
            } else {
                r--;
            }
        }
//         System.out.println(result);
        return result;
    }

    /**
     * Returns true if all tests pass. Add your own tests here!
     */
    public static boolean doTestsPass() {
        boolean result = true;
        result &= maxArea(new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7}) == 49;
        // TODO: add more tests (two bars, equal heights, zeros, empty ...)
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
