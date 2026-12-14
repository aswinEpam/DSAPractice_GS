import java.io.*;
import java.util.*;

public class Solution {

    /**
     * Returns {startIndex, length} of the longest run of identical
     * consecutive characters. Ties -> first occurrence. Empty -> {-1, 0}.
     * Example: longestUniformSubstring("abbbccda") -> {1, 3}
     */
    public static int[] longestUniformSubstring(String input) {
        // TODO: Implement
        if(input == null || input.length() == 0) {
            return new int[]{-1, 0};
        }
        int l = 0, r = 0;
        char currChar = '\0';
        int maxSize = 0;
        int left = -1;
        while(r < input.length()) {
            if(input.charAt(r) != currChar) {
                int currSize = r - l;
                if(currSize > maxSize) {
                    maxSize = currSize;
                    left = l;
                }
                currChar = input.charAt(r);
                l = r;
            }
            r++;
        }
        int currSize = r - l;
        if(currSize > maxSize) {
            maxSize = currSize;
            left = l;
        }
        
        return new int[]{left, maxSize};
    }

    /**
     * Returns true if all tests pass. Add your own tests here!
     */
    public static boolean doTestsPass() {
        boolean result = true;
        result &= Arrays.equals(longestUniformSubstring("abbbccda"), new int[]{1, 3});
        result &= Arrays.equals(longestUniformSubstring("aaabbcccc"), new int[]{5, 4});
        // TODO: add more tests (empty, single char, ties ...)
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
