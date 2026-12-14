import java.io.*;
import java.util.*;

public class Solution {

    /**
     * Starting at arr[startIndex], follow each element to the index it points to
     * until a cycle is found. Return the length of the cycle, or -1 if a jump leaves the array.
     * Examples: countLengthOfCycle([1, 0], 0) == 2, countLengthOfCycle([1, 2, 0], 0) == 3
     */
    public static int countLengthOfCycle(int[] arr, int startIndex) {
        // TODO: Implement
        HashSet<Integer> visited = new HashSet<>();
        Queue<Integer> queue = new LinkedList<>();
        queue.offer(startIndex);
        int pointerInCycle = -1;
        while(queue.size() > 0) {
            int ix = queue.peek();
            queue.poll();
            if(visited.contains(ix)) {
                pointerInCycle = ix;
                break;
            }
            visited.add(ix);
            if(arr[ix] >= arr.length) return -1;
            queue.offer(arr[ix]);
        }
        
        if(pointerInCycle == -1) {
            return -1;
        }
        
        int length = 1;
        int reference = pointerInCycle;
        pointerInCycle = arr[pointerInCycle];
        while(reference != pointerInCycle) {
            length++;
            pointerInCycle = arr[pointerInCycle];
        }
        System.out.println(length);
        return length;
    }

    /**
     * Returns true if all tests pass. Add your own tests here!
     */
    public static boolean doTestsPass() {
        boolean result = true;
        result &= countLengthOfCycle(new int[]{1, 0}, 0) == 2;
        result &= countLengthOfCycle(new int[]{1, 2, 0}, 0) == 3;
        result &= countLengthOfCycle(new int[]{1, 5}, 0) == -1;
        // TODO: add more tests (tail before cycle, out of bounds, self loop ...)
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
