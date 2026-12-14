import java.io.*;
import java.util.*;

/*
 * Instructions to candidate.
 *  1) Run this code in the REPL to observe its behaviour. The execution entry point is main().
 *  2) There are bugs in the implementation of atoi(). Consider adding some relevant tests.
 *  3) Correct the implementation of atoi(). Feel free to use print-style debugging
 *     in the absence of a true debugger.
 *  4) If time permits, consider adding robustness to atoi(). For example,
 *     what type of input checking would be useful?
 */
public class Solution {

    /**
     * Takes a string str and returns the integer value represented by the string.
     * Example: atoi("42") returns 42.
     *
     * @param str Input string representing an integer
     * @return Corresponding integer value
     */
    public static int atoi(String str) {
        int result = 0;
        int strLength = str.length();
        boolean isNegative = false;
        if(strLength == 1 && !Character.isDigit(str.charAt(0))) {
                throw new IllegalArgumentException("Illegal character");
        }
        for (int i = 0; i < strLength; i++) {
            if(i == 0 && str.charAt(i) == '-') {
                isNegative = true;
                continue;
            }
            if(str.charAt(i) == ' ') continue;
            if(i == 0 && str.charAt(i) == '+') continue;
            if(!Character.isDigit(str.charAt(i))) {
                throw new IllegalArgumentException("Illegal character");
            }
            if(Character.isDigit(str.charAt(i))) {
                result = result * 10 + str.charAt(i) - '0';
    //             System.out.println(result);
            }
        }
        if(!isNegative && result < 0) {
            throw new IllegalArgumentException("Overflow");
        }
        if(isNegative) result = result * -1;
        return result;
    }

    /**
     * Returns true if all tests pass. Otherwise, returns false.
     */
    public static boolean doTestsPass() {
        // TODO: Implement additional test cases.
        boolean result = true;
        result = result && (atoi("42") == 42);
        result = result && (atoi("123") == 123);
        result = result && (atoi("0") == 0);
        result = result && (atoi("9876") == 9876);
        result = result && (atoi("-256") == -256);
        result = result && (atoi("+7") == 7);
        return result;
    }

    /**
     * Execution entry point.
     */
    public static void main(String[] args) {
        if (doTestsPass()) {
            System.out.println("All tests pass");
        } else {
            System.out.println("There are test failures");
        }
    }
}
