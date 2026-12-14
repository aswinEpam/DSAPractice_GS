import java.io.*;
import java.util.*;

public class Solution {

    /**
     * A number is happy if repeatedly replacing it by the sum of the squares of
     * its digits eventually reaches 1.
     * Example: isHappy(19) -> true, isHappy(2) -> false
     */
    public static boolean isHappy(int n) {
        // TODO: Implement
        HashSet<Integer> unique = new HashSet<>();
        while(n != 1) {
            if(unique.contains(n)) return false;
            unique.add(n);
            n = replace(n);
        }
        return true;
    }
    
    private static int replace(int n) {
        int sum = 0;
        while(n > 0) {
            sum += (n % 10) * (n % 10);
            n = n / 10;
        }
        return sum;
    }

    /**
     * Returns true if all tests pass. Add your own tests here!
     */
    public static boolean doTestsPass() {
        boolean result = true;
        result &= isHappy(19);
        result &= !isHappy(2);
        // TODO: add more tests (1, 7, 100, a number in the 4-cycle ...)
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
