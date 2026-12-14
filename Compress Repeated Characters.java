import java.io.*;
import java.util.*;

public class Solution {

    /**
     * Run-length compresses s (no count for runs of 1); returns the original if the result is not shorter.
     * Example: compress("aaabcc") -> "a3bc2"; compress("aabb") -> "aabb"
     */
    public static String compress(String s) {
        // TODO: Implement
        if(s == null || s.length() == 0) {
            return s;
        }
        StringBuilder resultString = new StringBuilder();
        int count = 1;
        char currChar = s.charAt(0);
        for(int i = 1; i < s.length(); i++) {
            if(s.charAt(i) != currChar) {
                resultString.append(currChar);
                if(count > 1) {
                    resultString.append(String.valueOf(count));
                }
                currChar = s.charAt(i);
                count = 1;
            } else {
                count++;
            }
        }
        resultString.append(currChar);
        if(count > 1) {
            resultString.append(String.valueOf(count));
        }
        
        if(resultString.toString().length() < s.length()) {
            return resultString.toString();
        } 
        return s;
    }

    /**
     * Returns true if all tests pass. Add your own tests here!
     */
    public static boolean doTestsPass() {
        boolean result = true;
        result &= compress("aaabcc").equals("a3bc2");
        result &= compress("abc").equals("abc");
        result &= compress("abbbbbbbbbbbbc").equals("ab12c");
        // TODO: add more tests (empty, equal length, run of 10+ ...)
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
