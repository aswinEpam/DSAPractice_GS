import java.io.*;
import java.util.*;

public class Solution {

    /**
     * Returns the minimum number of rooms needed to host all meetings.
     * Example: minRooms([[0,30],[5,10],[15,20]]) -> 2
     */
    public static int minRooms(int[][] meetings) {
        // TODO: Implement
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        Arrays.sort(meetings, (int1, int2) -> Integer.compare(int1[0], int2[0]));
        for(int[] meeting : meetings) {
            if(pq.size() > 0 && pq.peek() <= meeting[0]) {
                pq.poll();
            }
            pq.offer(meeting[1]);
        }
        return pq.size();
    }

    /**
     * Returns true if all tests pass. Add your own tests here!
     */
    public static boolean doTestsPass() {
        boolean result = true;
        result &= minRooms(new int[][]{{0, 30}, {5, 10}, {15, 20}}) == 2;
        result &= minRooms(new int[][]{{1, 5}, {5, 10}}) == 1;
        // TODO: add more tests (empty, identical meetings, unsorted ...)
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
