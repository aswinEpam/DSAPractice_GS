import java.io.*;
import java.util.*;

public class Solution {

    /**
     * links has size n + 1 and contains values 1..n.
     * Starting at index 0, follow links[i] and return the first link that
     * is visited twice (the link that causes the redirect loop).
     * Example: findRedirectLoop([3,1,3,4,2]) -> 3   (0 -> 3 -> 4 -> 2 -> 3)
     */
    public static int findRedirectLoop(int[] links) {
        // TODO: Implement
//         if(links == null || links.length == 0) return -1;
//         Queue<Integer> queue = new LinkedList<>();
//         queue.offer(links[0]);
        
//         HashSet<Integer> visited = new HashSet<>();
//         while(queue.size() != 0) {
//             int currentNum = queue.peek();
//             if(visited.contains(currentNum)) return currentNum;
//             visited.add(currentNum);
//             queue.poll();
//             queue.offer(links[currentNum]);
//         }
        
//         O(1) Extra space:
        
        if(links == null || links.length == 0) return -1;
        Queue<Integer> queue = new LinkedList<>();
        queue.offer(0);
        
        
        while(queue.size() != 0) {
            int currentNum = queue.peek();
            if(links[currentNum] == -1) return currentNum;
            queue.poll();
            queue.offer(links[currentNum]);
            links[current]
        }
        
        
        return -1;
        
    }

    /**
     * Returns true if all tests pass. Add your own tests here!
     */
    public static boolean doTestsPass() {
        boolean result = true;
        result &= findRedirectLoop(new int[]{3, 1, 3, 4, 2}) == 3;
        result &= findRedirectLoop(new int[]{1, 3, 4, 2, 2}) == 2;
        // TODO: add more tests (self loop, value repeated many times ...)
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
