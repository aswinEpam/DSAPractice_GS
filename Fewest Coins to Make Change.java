import java.io.*;
import java.util.*;

public class Solution {

    /**
     * Returns the fewest coins needed to make amount, or -1 if impossible.
     * Example: minCoins([1, 2, 5], 11) -> 3
     */
    private static int MAX_VALUE = 100000;
    private static record Element(int amount, int index) {}
    private static int solve(HashMap<Element, Integer> mem, int[] coins, int ix, int amount) {
        if(amount == 0) return 0;
        if(ix == coins.length) return MAX_VALUE;
        int pick = MAX_VALUE;
        int notPick = MAX_VALUE;
        if(mem.containsKey(new Element(amount, ix))) {
            return mem.get(new Element(amount, ix));
        }
        if(coins[ix] <= amount) {
            pick = 1 + Math.min(solve(mem, coins, ix + 1, amount - coins[ix]), 
                                solve(mem, coins, ix, amount - coins[ix]));
        }
        notPick = solve(mem, coins, ix + 1, amount);
        mem.put(new Element(amount, ix), Math.min(notPick, pick));
        return mem.get(new Element(amount, ix));
    }
    public static int minCoins(int[] coins, int amount) {
        // TODO: Implement
        HashMap<Element, Integer> mem = new HashMap<>();
//         int ans = solve(mem, coins, 0, amount);
        for(int i = 0; i <= coins.length; i++) {
            mem.put(new Element(0, i), 0);
        }
        for(int i = 1; i<= amount; i++) {
            mem.put(new Element(i, coins.length), MAX_VALUE);
        }
        
        for(int i = 1; i <= amount; i++) {
            for(int j = coins.length - 1; j >= 0; j--) {
                int pick = MAX_VALUE;
                if(coins[j] <= i) {
                    pick = 1 + Math.min(mem.get(new Element(i - coins[j], j + 1)),
                                       mem.get(new Element(i - coins[j], j)));
                }
                int notPick = mem.get(new Element(i, j + 1));
                mem.put(new Element(i, j), Math.min(pick, notPick));
            }
        }
        int ans = mem.get(new Element(amount, 0));
        if(ans == MAX_VALUE) return -1;
        return ans;
    }

    /**
     * Returns true if all tests pass. Add your own tests here!
     */
    public static boolean doTestsPass() {
        boolean result = true;
        result &= minCoins(new int[]{1, 2, 5}, 11) == 3;
        result &= minCoins(new int[]{2}, 3) == -1;
        // TODO: add more tests (amount 0, greedy trap [1,3,4] -> 6 ...)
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
