import java.io.*;
import java.util.*;

public class Solution {

    /**
     * Returns the largest sum of a contiguous, non-empty subarray of nums.
     * Example: maxSubarraySum([-2,1,-3,4,-1,2,1,-5,4]) -> 6
     */
    public static int maxSubarraySum(int[] nums) {
        // TODO: Implement
        int runningSum = 0;
        int maxSum = Integer.MIN_VALUE;
        int maxVal = Integer.MIN_VALUE;
        for(int n : nums) {
            maxVal = Math.max(maxVal, n);
            runningSum += n;
            if(runningSum < 0) {
                runningSum = 0;
            }
            maxSum = Math.max(maxSum, runningSum);
        }
//         System.out.println(maxSum + " " + maxVal);
        if(maxVal < 0) return maxVal;
        return maxSum;
    }

    /**
     * Returns true if all tests pass. Add your own tests here!
     */
    public static boolean doTestsPass() {
        boolean result = true;
        result &= maxSubarraySum(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}) == 6;
        result &= maxSubarraySum(new int[]{-2, -1, -3}) == -1;
        // TODO: add more tests (all negative, single element, all zeros ...)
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
