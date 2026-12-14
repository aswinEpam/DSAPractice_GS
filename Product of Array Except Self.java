import java.io.*;
import java.util.*;

public class Solution {

    /**
     * Returns an array where element i is the product of all elements of nums except nums[i]. No division.
     * Example: productExceptSelf([1,2,3,4]) -> [24, 12, 8, 6]
     */
    public static int[] productExceptSelf(int[] nums) {
        // TODO: Implement
        int[] left = new int[nums.length];
        int[] right = new int[nums.length];
        int[] ans = new int[nums.length];
        left[0] = 1;
        right[nums.length - 1] = 1;
        for(int i = 1; i < nums.length; i++) {
            left[i] = left[i - 1] * nums[i - 1];
        }
        for(int i = nums.length - 2; i >= 0; i--) {
            right[i] = right[i + 1] * nums[i + 1];
        }
        for(int i = 0; i < nums.length; i++) {
            ans[i] = left[i] * right[i];
        }
        return ans;
    }

    /**
     * Returns true if all tests pass. Add your own tests here!
     */
    public static boolean doTestsPass() {
        boolean result = true;
        result &= Arrays.equals(productExceptSelf(new int[]{1, 2, 3, 4}), new int[]{24, 12, 8, 6});
        // TODO: add more tests (zeros, negatives, two elements ...)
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
