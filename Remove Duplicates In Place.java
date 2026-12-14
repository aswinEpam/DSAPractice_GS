import java.io.*;
import java.util.*;

public class Solution {

    /**
     * Removes duplicates from a sorted array in place and returns the count of distinct values.
     * The first `count` slots must hold the distinct values in order.
     * Example: removeDuplicates([1,1,2]) -> 2, nums becomes [1,2,...]
     */
    public static int removeDuplicates(int[] nums) {
        // TODO: Implement
        HashSet<Integer> unique = new HashSet<>();
        int ix = 0;
        for(int i = 0; i < nums.length; i++) {
            if(!unique.contains(nums[i])) {
                nums[ix] = nums[i];
                ix++;
            }
            unique.add(nums[i]);
        }
        return unique.size();
    }

    /**
     * Returns true if all tests pass. Add your own tests here!
     */
    public static boolean doTestsPass() {
        boolean result = true;
        int[] a = {1, 1, 2};
        int len = removeDuplicates(a);
        result &= len == 2 && a[0] == 1 && a[1] == 2;
        // TODO: add more tests (empty, all equal, no duplicates ...)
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
