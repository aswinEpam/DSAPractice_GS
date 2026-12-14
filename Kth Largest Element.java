import java.io.*;
import java.util.*;

public class Solution {

    /**
     * Returns the k-th largest value of nums (duplicates count separately).
     * Example: findKthLargest([3,2,1,5,6,4], 2) -> 5
     */
    public static int findKthLargest(int[] nums, int k) {
        // TODO: Implement
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int i = 0; i < nums.length; i++) {
            pq.offer(nums[i]);
            if(pq.size() > k) pq.poll();
        }
        return pq.peek();
    }

    /**
     * Returns true if all tests pass. Add your own tests here!
     */
    public static boolean doTestsPass() {
        boolean result = true;
        result &= findKthLargest(new int[]{3, 2, 1, 5, 6, 4}, 2) == 5;
        // TODO: add more tests (duplicates, k = 1, k = n, negatives ...)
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
