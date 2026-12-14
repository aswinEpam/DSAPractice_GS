import java.io.*;
import java.util.*;

public class Solution {

    /**
     * nums contains only 0s and 1s. Delete exactly one element and return the
     * length of the longest subarray containing only 1s (0 if none).
     * Example: [1,1,0,1] -> 3
     */
    public static int longestSubarray(int[] nums) {
        // TODO: Implement
        int deleted = 0;
        int result = 0;
        int l = 0, r = 0;
        while(r < nums.length) {
            if(nums[r] == 0) {
                if(deleted > 0) {
                    while(nums[l] != 0) {
                        l++;
                    }
                    l++;
                } else {
                    deleted++;
                }
            }
            result = Math.max(result, r - l + 1 - deleted);
            r++;
        }
//         System.out.println(result);
        return deleted == 0 ? result - 1 : result;
    }

    /**
     * Returns true if all tests pass. Add your own tests here!
     */
    public static boolean doTestsPass() {
        boolean result = true;
        result &= longestSubarray(new int[]{1, 1, 0, 1}) == 3;
        result &= longestSubarray(new int[]{1, 1, 1}) == 2;
        result &= longestSubarray(new int[]{1}) == 0;
        result &= longestSubarray(new int[]{0, 1, 1, 1, 0, 1, 1, 0, 1}) == 5;
        // TODO: add more tests (all ones, all zeros, single element ...)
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
