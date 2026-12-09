import java.io.*;
import java.util.*;

public class Solution {

    /**
     * Returns the length of the longest substring of s without repeating characters.
     * Examples: "abcabcbb" -> 3 ("abc"), "bbbb" -> 1, "pwwkew" -> 3 ("wke")
     */
    public static int lengthOfLongestSubstring(String s) {
        if(s == null || s.length() == 0) return 0;
        HashSet<Character> unique = new HashSet<>();
        int l = 0, r = 0;
        int maxLength = 0;
        while(r < s.length()) {
            char currChar = s.charAt(r);
            while(unique.contains(currChar)) {
//                 System.out.println("Removing: " + s.charAt(l));
                unique.remove(s.charAt(l));
                l++;
            }
            if(r - l + 1 > maxLength) {
                maxLength = r - l + 1;
            }
            unique.add(currChar);
            r++;
        }
//         System.out.println(maxLength);
        return maxLength;
    }

    /**
     * Returns true if all tests pass. Add your own tests here!
     */
    public static boolean doTestsPass() {
        boolean result = true;
        result &= lengthOfLongestSubstring("abcabcbb") == 3;
        result &= lengthOfLongestSubstring("bbbb") == 1;
        // TODO: add more tests ("", "pwwkew", "abba" ...)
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
