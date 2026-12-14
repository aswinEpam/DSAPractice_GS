import java.io.*;
import java.util.*;

public class Solution {

    /**
     * Returns the second smallest DISTINCT value in arr.
     * Throws IllegalArgumentException if it does not exist.
     * Example: secondSmallest([5, 2, 8, 1, 3]) -> 2
     */
    public static int secondSmallest(int[] arr) {
        // TODO: Implement
//         System.out.println("Start");
//         for(int n : arr) {
//             System.out.print(n + "\t");
//         }
//         System.out.println("");
        long high1 = Long.MAX_VALUE;
        long high2 = Long.MAX_VALUE;
        for(int num : arr) {
//             System.out.println(num);
//             System.out.println(high1);
//             System.out.println(high2 + "\n");
            if(num < high1) {
                high2 = high1;
                high1 = num;
            }
            if(num > high1 && num < high2) {
                high2 = num;
            }
        }
        if(high2 == Long.MAX_VALUE) {
            throw new IllegalArgumentException("No unique second highest element found");
        }
//         System.out.println("Return: " + high2);
        return (int)high2;
    }

    /**
     * Returns true if all tests pass. Add your own tests here!
     */
    public static boolean doTestsPass() {
        boolean result = true;
        result &= secondSmallest(new int[]{5, 2, 8, 1, 3}) == 2;
        result &= secondSmallest(new int[]{1, 1, 2, 3, 4}) == 2;
        // TODO: add more tests (negatives, all equal -> exception, empty ...)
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
