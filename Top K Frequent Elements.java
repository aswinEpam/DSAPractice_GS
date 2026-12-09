import java.io.*;
import java.util.*;

public class Solution {

    /**
     * Returns the k most frequent elements of nums (any order).
     * Example: topKFrequent([1,1,1,2,2,3], 2) -> [1, 2]
     */
    public static int[] topKFrequent(int[] nums, int k) {
        // TODO: Implement
        HashMap<Integer, Integer> freq = new HashMap<>();
        for(int n : nums) {
            freq.merge(n, 1, Integer::sum);
        }
        record Pair(int first, int second) {}
        PriorityQueue<Pair> pq = new PriorityQueue<>
            (Comparator.comparingInt(Pair::second).thenComparing(Pair::first));
        
        for(Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            Pair p = new Pair(entry.getKey(), entry.getValue());
            pq.offer(p);
            if(pq.size() > k) pq.poll();
        }
        
        int[] result = new int[k];
        int i = 0;
        while(pq.size() > 0) {
            result[i] = pq.poll().first;
            i++;
        }
        return result;
    }

    /**
     * Returns true if all tests pass. Add your own tests here!
     */
    public static boolean doTestsPass() {
        boolean result = true;
        int[] r1 = topKFrequent(new int[]{1, 1, 1, 2, 2, 3}, 2);
        Arrays.sort(r1);
        result &= Arrays.equals(r1, new int[]{1, 2});
        // TODO: add more tests (single element, negatives, k = all distinct ...)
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
