import java.io.*;
import java.util.*;

public class Solution {

    /**
     * Returns how many units of water the elevation map can hold.
     * Example: trap([4,2,0,3,2,5]) -> 9
     */
    public static int trap(int[] height) {
        // TODO: Implement
        if(height == null || height.length == 0) {
            return 0;
        }
        int[] left = new int[height.length];
        int[] right = new int[height.length];
        int water = 0;
        left[0] = 0;
        right[height.length - 1] = 0;
        for(int i = 1; i < height.length; i++) {
            left[i] = Math.max(left[i - 1], height[i - 1]);
        }
        for(int i = height.length - 2; i >= 0; i--) {
            right[i] = Math.max(right[i + 1], height[i + 1]);
        }
        for(int i = 0; i < height.length; i++) {
            int currentCapacity = Math.min(left[i], right[i]) - height[i];
            if(currentCapacity > 0) {
                water += currentCapacity;
            }
        }
        return water;
    }

    /**
     * Returns true if all tests pass. Add your own tests here!
     */
    public static boolean doTestsPass() {
        boolean result = true;
        result &= trap(new int[]{4, 2, 0, 3, 2, 5}) == 9;
        // TODO: add more tests (empty, single bar, staircase, flat ...)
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
