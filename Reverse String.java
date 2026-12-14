import java.io.*;
import java.util.*;

public class Solution {

    /**
     * public static String reverseStr(String str)
     *
     * Takes String str and returns a new String
     * such that the characters are in reversed order.
     *
     * Example: reverseStr(str) where str is "abcd"
     * returns "dcba".
     */
    public static String reverseStr(String str) {
        // TODO: Implement
        if(str == null) {
            return null;
        }
        StringBuilder returnString = new StringBuilder("");
        for(int i = str.length() - 1; i >= 0; i--) {
            returnString.append(str.charAt(i));
        }
        return returnString.toString();
    }

    /**
     * public static boolean doTestsPass()
     *
     * Returns true if all tests pass.
     * Otherwise returns false.
     */
    public static boolean doTestsPass() {
        // TODO: implement more tests, please
        // feel free to make testing more elegant
        boolean result = true;
        result = result && reverseStr("abcd").equals("dcba");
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
