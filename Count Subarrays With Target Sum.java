import java.io.*;
import java.util.*;

public class Solution {

    /**
     * Returns how many contiguous non-empty subarrays of nums sum to k.
     * Example: subarraySum([1,1,1], 2) -> 2
     */
    public static int subarraySum(int[] nums, int k) {
        // TODO: Implement
        HashMap<Integer, Integer> freq = new HashMap<>();
        int runningSum = 0;
        freq.put(0, 1);
        int count = 0;
        for(int n : nums) {
            runningSum += n;
            if(freq.containsKey(runningSum - k)) {
                count += freq.get(runningSum - k);
            }
            freq.merge(runningSum, 1, Integer::sum);
        }
        return count;
    }

    /**
     * Returns true if all tests pass. Add your own tests here!
     */
    public static boolean doTestsPass() {
        boolean result = true;
        result &= subarraySum(new int[]{1, 1, 1}, 2) == 2;
        // TODO: add more tests (negatives, zeros, negative k, single element ...)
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
