import java.io.*;
import java.util.*;

public class Solution {

    /**
     * Returns the length of the longest substring that can be turned into one repeated letter
     * by replacing at most k characters.
     * Example: characterReplacement("AABABBA", 1) -> 4
     */
    public static int characterReplacement(String s, int k) {
        // TODO: Implement
        int result = 0;
        for(int i = 0; i < 26; i++) {
            char currentChar = (char) ('A' + i);
            int l = 0, r = 0;
            int tempK = k;
            while(r < s.length()) {
                if(s.charAt(r) != currentChar) {
                    if(tempK == 0) {
                        while(l < r && s.charAt(l) == currentChar) {
                            l++;
                        }
                        l++;
                    } else {
                        tempK--;
                    }
                }
                result = Math.max(result, r - l + 1);
                r++;
            }
        }
        return result;
    }

    /**
     * Returns true if all tests pass. Add your own tests here!
     */
    public static boolean doTestsPass() {
        boolean result = true;
        result &= characterReplacement("AABABBA", 1) == 4;
        // TODO: add more tests (empty, k = 0, all equal, ...)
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
