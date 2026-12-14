import java.io.*;
import java.util.*;

public class Solution {

    /**
     * Generates x0 = seed, then x = (x * a + b) mod m repeatedly. Returns the first
     * value that is generated for the second time.
     * Example: firstRepeat(3, 2, 0, 8) -> 0   (sequence 3, 6, 4, 0, 0)
     */
    public static int firstRepeat(int seed, int a, int b, int m) {
        // TODO: Implement
        HashSet<Long> uniqueCheck = new HashSet<>();
        long seedLong = seed;
        uniqueCheck.add(seedLong);
        while(true) {
            seedLong = (seedLong * a + b) % m;
            if(uniqueCheck.contains(seedLong)) {
                return (int)seedLong;
            }
            uniqueCheck.add(seedLong);
        }
    }

    /**
     * Returns true if all tests pass. Add your own tests here!
     */
    public static boolean doTestsPass() {
        boolean result = true;
        result &= firstRepeat(3, 2, 0, 8) == 0;
        result &= firstRepeat(1, 2, 1, 7) == 1;
        result &= firstRepeat(999999, 999998, 999997, 1000000) == 999999;
        // TODO: add more tests (m = 1, tails, big modulus ...)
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
