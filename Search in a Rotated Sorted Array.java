import java.io.*;
import java.util.*;

public class Solution {

    /**
     * Returns the index of target in a rotated sorted array of distinct integers, or -1.
     * Target: O(log n).
     * Example: [4, 5, 6, 7, 0, 1, 2], target 0 -> 4
     */
    public static int search(int[] nums, int target) {
        // TODO: Implement
        int low = 0, high = nums.length - 1;
        while(low <= high) {
            int mid = low + (high - low) / 2;
            if(nums[mid] == target) {
                return mid;
            }
            
            if(nums[mid] >= nums[low]) {
                if(target < nums[mid] && target >= nums[low]) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            } else {
                if(target > nums[mid] && target <= nums[high]) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }
        }
        return -1;
    }

    /**
     * Returns true if all tests pass. Add your own tests here!
     */
    public static boolean doTestsPass() {
        boolean result = true;
        result &= search(new int[]{4, 5, 6, 7, 0, 1, 2}, 0) == 4;
        result &= search(new int[]{4, 5, 6, 7, 0, 1, 2}, 3) == -1;
        result &= search(new int[]{3, 1}, 1) == 1;
        // TODO: add more tests (single element, two elements, not rotated ...)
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
