import java.io.*;
import java.util.*;

public class Solution {

    /**
     * Returns the length of the shortest contiguous subarray with sum >= target, or 0 if none.
     * Example: minSubArrayLen(7, [2,3,1,2,4,3]) -> 2
     */
    public static int minSubArrayLen(int target, int[] nums) {
        // TODO: Implement
        int result = Integer.MAX_VALUE;
        int l = 0, r = 0;
        int runningSum = 0;
        while(r < nums.length) {
            runningSum += nums[r];
            while(l <= r && runningSum >= target) {
                if(runningSum >= target) {
                    result = Math.min(result, r - l + 1);
                }
                runningSum -= nums[l];
                l++;
            }
            r++;
        }
//         System.out.println(result);
        return result == Integer.MAX_VALUE ? 0 : result;
    }

    /**
     * Returns true if all tests pass. Add your own tests here!
     */
    public static boolean doTestsPass() {
        boolean result = true;
        result &= minSubArrayLen(7, new int[]{2, 3, 1, 2, 4, 3}) == 2;
        result &= minSubArrayLen(11, new int[]{1, 2, 3, 4, 5}) == 3;
        result &= minSubArrayLen(8, new int[]{3, 1, 1, 1, 4, 1, 5}) == 3;
        result &= minSubArrayLen(6, new int[]{10, 2, 3}) == 1;
        // TODO: add more tests (single element, unreachable, whole array, empty ...)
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
