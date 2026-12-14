import java.io.*;
import java.util.*;

public class Solution {

    /**
     * Returns the smallest element of a rotated sorted array of distinct integers.
     * Target: O(log n).
     * Example: [3, 4, 5, 1, 2] -> 1
     */
    public static int findMin(int[] nums) {
        // TODO: Implement
        if(nums == null || nums.length == 0) {
            throw new IllegalArgumentException("invalid input");
        }
        int high = nums.length - 1, low = 0;
        int potentialAns = Integer.MAX_VALUE;
        while(low <= high) {
            int mid = low + (high - low) / 2;
            int midVal = nums[mid];
            int highVal = nums[high];
            int lowVal = nums[low];
//             System.out.println(midVal);
            potentialAns = Math.min(potentialAns, midVal);
            if(midVal > lowVal) {
                if(midVal < highVal) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            } else {
                if(highVal < midVal) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }
        }
        return potentialAns;
    }

    /**
     * Returns true if all tests pass. Add your own tests here!
     */
    public static boolean doTestsPass() {
        boolean result = true;
        result &= findMin(new int[]{3, 4, 5, 1, 2}) == 1;
        result &= findMin(new int[]{11, 13, 15, 17}) == 11;
        result &= findMin(new int[]{4, 5, 6, 7, 0, 1, 2}) == 0;
        // TODO: add more tests (single element, two elements, minimum at the end ...)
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
