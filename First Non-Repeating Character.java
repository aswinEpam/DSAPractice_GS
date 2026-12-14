import java.io.*;
import java.util.*;

public class Solution {

    /**
     * char findFirst(String input)
     * Finds the first character that does not repeat anywhere in the input string.
     * Given "apple", the answer is 'a'
     * Given "racecars", the answer is 'e'
     * Given "ababdc", the answer is 'd'
     * If no character is unique (or input is empty) return Character.MIN_VALUE.
     */
    public static char findFirst(String input) {
        // TODO: Implement solution
        HashMap<Character, Integer> freq = new HashMap<>();
        for(int i = 0; i < input.length(); i++) {
            freq.merge(input.charAt(i), 1, Integer::sum);
        }
        for(int i = 0; i < input.length(); i++) {
            if(freq.get(input.charAt(i)) == 1) {
                return input.charAt(i);
            }
        }
        return Character.MIN_VALUE;
    }

    /**
     * boolean doTestsPass()
     * Returns true if all tests pass. Otherwise returns false.
     */
    public static boolean doTestsPass() {
        // TODO: implement more tests, please
        // feel free to make testing more elegant
        String[] inputs = {"apple", "racecars", "ababdc"};
        char[] outputs = {'a', 'e', 'd'};

        boolean result = true;
        for (int i = 0; i < inputs.length; i++) {
            boolean ok = findFirst(inputs[i]) == outputs[i];
            result = result && ok;
            if (!ok) {
                System.out.println("Test failed for: " + inputs[i]);
            } else {
                System.out.println("Test passed for: " + inputs[i]);
            }
        }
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
