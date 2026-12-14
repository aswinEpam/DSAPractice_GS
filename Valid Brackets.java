import java.io.*;
import java.util.*;

public class Solution {

    /**
     * Returns true if every bracket is closed by the same type, in the correct order.
     * Example: isValid("([{}])") -> true; isValid("([)]") -> false; isValid("") -> true
     */
    public static boolean isValid(String s) {
        // TODO: Implement
        Stack<Character> stack = new Stack<>();
        for(int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if(stack.size() == 0 || c == '(' || c == '{' || c == '[') {
                stack.push(c);
                continue;
            }
            if(c == ')' && stack.peek() == '(') {
                stack.pop();
            }
            if(c == '}' && stack.peek() == '{') {
                stack.pop();
            }
            if(c == ']' && stack.peek() == '[') {
                stack.pop();
            }
        }
        return stack.size() == 0;
    }

    /**
     * Returns true if all tests pass. Add your own tests here!
     */
    public static boolean doTestsPass() {
        boolean result = true;
        result &= isValid("()[]{}");
        result &= !isValid("(]");
        result &= !isValid("(((()))");
        // TODO: add more tests (empty, only closing, interleaved ...)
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
