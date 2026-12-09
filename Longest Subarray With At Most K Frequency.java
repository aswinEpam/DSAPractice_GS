import java.io.*;
import java.util.*;

public class Solution {

    /**
     * Returns the length of the longest contiguous subarray in which
     * every element occurs at most k times.
     * Example: maxSubarrayLength([1,2,3,1,2,3,1], 2) -> 6
     */
    public static int maxSubarrayLength(int[] nums, int k) {
        // TODO: Implement
        HashMap<Integer, Integer> freq = new HashMap<>();
        int l = 0, r = 0;
        int maxSize = 0;
        while(r < nums.length) {
            int num = nums[r];
            freq.merge(num, 1, Integer::sum);
            while(freq.get(num) > k) {
                freq.merge(nums[l], -1, Integer::sum);
                l++;
            }
            if(r - l + 1 > maxSize) {
                maxSize = r - l + 1;
            }
            r++;
        }
        return maxSize;
    }

    /**
     * Returns true if all tests pass. Add your own tests here!
     */
    public static boolean doTestsPass() {
        boolean result = true;
        result &= maxSubarrayLength(new int[]{1, 2, 3, 1, 2, 3, 1}, 2) == 6;
        result &= maxSubarrayLength(new int[]{1, 2, 1, 2, 1}, 1) == 2;
        // TODO: add more tests (all unique, all identical, negatives ...)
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
