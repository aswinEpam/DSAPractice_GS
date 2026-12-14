import java.io.*;
import java.util.*;

public class Solution {

    /**
     * Returns the largest sum of any k consecutive elements.
     * Throws IllegalArgumentException if k < 1 or k > nums.length.
     * Example: maxSumWindow([2,1,5,1,3,2], 3) -> 9
     */
    public static int maxSumWindow(int[] nums, int k) {
        // TODO: Implement
        if(k== 0 || k > nums.length) {
            throw new IllegalArgumentException("k larger");
        }
        int l = 0, r = 0;
        int currentSum = 0;
        int maxSum = 0;
        for(int i = 0; i < k; i++) {
            currentSum += nums[i];
        }
        maxSum = currentSum;
        r = k;
        while(r < nums.length) {
            currentSum += nums[r++];
            currentSum -= nums[l++];
            maxSum = Math.max(maxSum, currentSum);
        }
        return maxSum;
    }

    /**
     * Returns true if all tests pass. Add your own tests here!
     */
    public static boolean doTestsPass() {
        boolean result = true;
        result &= maxSumWindow(new int[]{2, 1, 5, 1, 3, 2}, 3) == 9;
        // TODO: add more tests (all negative, k = 1, k = n, invalid k ...)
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
