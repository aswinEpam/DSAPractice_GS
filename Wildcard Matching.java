import java.io.*;
import java.util.*;

public class Solution {

    /**
     * Returns true if the pattern (which may contain '?' and '*')
     * matches the ENTIRE text.
     *   '?' matches exactly one character
     *   '*' matches any sequence of characters, including empty
     * Example: isMatch("ab*cd", "abdefcd") -> true
     */
    private static record Index(int i, int j) {}
    private static boolean solve(HashMap<Index, Boolean> mem, 
                                 String pattern, String text, int i, int j) {
        if(i == -1) {
            if(j == -1) return true;
            else return false;
        }
        if(j == -1) {
            while(i != 0) {
                if(pattern.charAt(i) != '*') return false;
                i--;
            }
            return true;
        }
        if(mem.containsKey(new Index(i, j))) {
            return mem.get(new Index(i, j));
        }
        if(pattern.charAt(i) == '?' || pattern.charAt(i) == text.charAt(j)) {
            mem.put(new Index(i, j), solve(mem, pattern, text, i - 1, j - 1));
            return mem.get(new Index(i, j));
        }
        if(pattern.charAt(i) == '*') {
            mem.put(new Index(i, j), (solve(mem, pattern, text, i - 1, j - 1) || solve(mem, pattern, text, i, j - 1) 
                    || solve(mem, pattern, text, i - 1, j)));
            return mem.get(new Index(i, j));
        }
        mem.put(new Index(i, j), false);
        return mem.get(new Index(i, j));
    }
    public static boolean isMatch(String pattern, String text) {
        // TODO: Implement
        if(pattern.length() == 0) {
            if(text.length() == 0) return true;
            return false;
        }
        if(text.length() == 0) {
            for(int i = 0; i < pattern.length(); i++) {
                if(pattern.charAt(i) != '*') {
                    return false;
                }
            }
            return true;
        }
        HashMap<Index, Boolean> mem = new HashMap<>();
        
        for(int j = 0; j < text.length(); j++) {
            if(j == 0) {
                mem.put(new Index(0, j), true);
            } else {
                mem.put(new Index(0, j), false);
            }
        }
        boolean nonStarStart = false;
        for(int i = 0; i < pattern.length(); i++) {
            if(pattern.charAt(i) != '*') {
                nonStarStart = true;
                mem.put(new Index(i, 0), false);
            } else {
                if(nonStarStart) {
                    mem.put(new Index(i, 0), false);
                } else {
                    mem.put(new Index(i, 0), true);
                }
            }
        }
        
        for(int i = 1; i <= pattern.length(); i++) {
            for(int j = 1; j <= text.length(); j++) {
                
            }
        }
        
        
        return solve(mem, pattern, text, pattern.length() - 1, text.length() - 1);
//         return pattern.equals(text);
    }

    /**
     * Returns true if all tests pass. Add your own tests here!
     */
    public static boolean doTestsPass() {
        boolean result = true;
        result &= isMatch("ab*cd", "abdefcd") == true;
        result &= isMatch("ab?cd", "abdefcd") == false;
        // TODO: add more tests (empty strings, only stars, backtracking ...)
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
