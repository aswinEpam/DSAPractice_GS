import java.io.*;
import java.util.*;

public class Solution {

    /**
     * Returns the maximum total with no two adjacent kiosks emptied.
     * Example: maxHaul([2, 7, 9, 3, 1]) -> 12
     */
    private static int solve(int[] cash, int i) {
        if(i < 0) return 0;
        int pick = cash[i] + solve(cash, i - 2);
        int notPick = solve(cash, i - 1);
        return Math.max(pick, notPick);
    }
    public static int maxHaul(int[] cash) {
        // TODO: Implement
        if(cash == null || cash.length == 0) return 0;
        if(cash.length == 1) return cash[0];
        HashMap<Integer, Integer> mem = new HashMap<>();
        mem.put(0, cash[0]);
        mem.put(1, Math.max(cash[0], cash[1]));
        for(int i = 2; i < cash.length; i++) {
            mem.put(i, Math.max(cash[i] + mem.get(i - 2), mem.get(i - 1)));
        }
        return mem.get(cash.length - 1);
    }

    /**
     * Returns true if all tests pass. Add your own tests here!
     */
    public static boolean doTestsPass() {
        boolean result = true;
        result &= maxHaul(new int[]{2, 7, 9, 3, 1}) == 12;
        result &= maxHaul(new int[]{}) == 0;
        // TODO: add more tests (single kiosk, [2,1,1,2] ...)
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
