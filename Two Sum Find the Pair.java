import java.io.*;
import java.util.*;

public class Solution {

    /**
     * Returns the indexes of the two different elements of nums that add up to target (any order).
     * Example: twoSum([2,7,11,15], 9) -> [0, 1]
     */
    public static int[] twoSum(int[] nums, int target) {
        // TODO: Implement
        HashMap<Integer, Integer> valueIxMap = new HashMap<>();
        for(int i = 0; i < nums.length; i++) {
            int n = nums[i];
            if(valueIxMap.containsKey(target - n)) {
                return new int[]{i, valueIxMap.get(target - n)};
            }
            valueIxMap.put(n, i);
        }
        return new int[0];
    }

    /**
     * Returns true if all tests pass. Add your own tests here!
     */
    public static boolean doTestsPass() {
        boolean result = true;
        int[] r1 = twoSum(new int[]{2, 7, 11, 15}, 9);
        Arrays.sort(r1);
        result &= Arrays.equals(r1, new int[]{0, 1});
        // TODO: add more tests (duplicates, negatives, zeros, pair at both ends ...)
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
