import java.io.*;
import java.util.*;

public class Solution {

    /**
     * Converts a valid Roman numeral (1..3999) to an integer.
     * Example: romanToInt("MCMXCIV") -> 1994; romanToInt("IV") -> 4
     */
    public static int romanToInt(String s) {
        // TODO: Implement
        HashMap<Character, Integer> romanIntMap = new HashMap<>();
        romanIntMap.put('I', 1);
        romanIntMap.put('V', 5);
        romanIntMap.put('X', 10);
        romanIntMap.put('L', 50);
        romanIntMap.put('C', 100);
        romanIntMap.put('D', 500);
        romanIntMap.put('M', 1000);
        
        int result = 0;
        for(int i = 0; i < s.length(); i++) {
            if(i < s.length() - 1 && romanIntMap.get(s.charAt(i)) < romanIntMap.get(s.charAt(i + 1))) {
                result -= romanIntMap.get(s.charAt(i));
            } else {
                result += romanIntMap.get(s.charAt(i));
            }
        }
        return result;
    }

    /**
     * Returns true if all tests pass. Add your own tests here!
     */
    public static boolean doTestsPass() {
        boolean result = true;
        result &= romanToInt("III") == 3;
        result &= romanToInt("IV") == 4;
        // TODO: add more tests (IX, MCMXCIV, single symbol, 3999 ...)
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
