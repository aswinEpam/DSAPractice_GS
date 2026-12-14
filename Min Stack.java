import java.io.*;
import java.util.*;

public class Solution {

    /**
     * A stack that also reports its minimum in O(1).
     *   push(x), pop() (returns the value), top(), getMin()
     * pop/top/getMin throw IllegalStateException when the stack is empty.
     */
    public static class MinStack {
        Stack<Integer> mainStack;
        Stack<Integer> secStack;
        public MinStack() {
            // TODO: initialise your data structures
            mainStack = new Stack<>();
            secStack = new Stack<>();
        }

        public void push(int x) {
            // TODO: Implement
            mainStack.push(x);
            if(secStack.size() == 0 || secStack.peek() >= x) {
                secStack.push(x);
            }
        }

        public int pop() {
            // TODO: Implement
            if(mainStack.size() == 0) {
                throw new IllegalStateException("Stack empty");
            }
            int val = mainStack.pop();
            if(secStack.peek() == val) {
                secStack.pop();
            }
            return val;
        }

        public int top() {
            // TODO: Implement
            
            if(mainStack.size() == 0) {
                throw new IllegalStateException("Stack empty");
            }
            return mainStack.peek();
        }

        public int getMin() {
            // TODO: Implement
            if(secStack.size() == 0) {
                throw new IllegalStateException("Stack empty");
            }
            return secStack.peek();
        }
    }

    /**
     * Returns true if all tests pass. Add your own tests here!
     */
    public static boolean doTestsPass() {
        boolean result = true;
        MinStack s = new MinStack();
        s.push(-2);
        s.push(0);
        s.push(-3);
        result &= s.getMin() == -3;
        s.pop();
        result &= s.top() == 0;
        result &= s.getMin() == -2;
        // TODO: add more tests (duplicates of the minimum, empty stack ...)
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
