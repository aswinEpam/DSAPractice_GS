import java.io.*;
import java.util.*;

public class Solution {

    /**
     * Returns the maximum profit from one buy followed by a later sell (0 if no profit is possible).
     * Example: maxProfit([7,1,5,3,6,4]) -> 5
     */
    public static int maxProfit(int[] prices) {
        // TODO: Implement
        int profit = 0;
        int buy = Integer.MAX_VALUE;
        for(int n : prices) {
            if(n < buy) {
                buy = n;
            } else {
                profit = Math.max(profit, n - buy);
            }
        }
        return profit;
    }

    /**
     * Returns true if all tests pass. Add your own tests here!
     */
    public static boolean doTestsPass() {
        boolean result = true;
        result &= maxProfit(new int[]{7, 1, 5, 3, 6, 4}) == 5;
        // TODO: add more tests (falling prices, single day, minimum after the maximum ...)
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
