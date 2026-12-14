import java.io.*;
import java.util.*;

public class Solution {

    /**
     * Returns the k points closest to the origin (any order).
     * Example: kClosest([[1,3],[-2,2]], 1) -> [[-2,2]]
     */
    public static int[][] kClosest(int[][] points, int k) {
        // TODO: Implement
        record PointDistance(int x, int y, double distance) {}
        PriorityQueue<PointDistance> pq = 
            new PriorityQueue<>(Comparator.comparingDouble(PointDistance::distance).reversed());
        for(int[] point : points) {
            double distance = Math.sqrt((point[0] * point[0]) + (point[1] * point[1]));
            PointDistance element = new PointDistance(point[0], point[1], distance);
            pq.offer(element);
            if(pq.size() > k) pq.poll();
        }
        int[][] result = new int[k][2];
        for(int i = 0; i < k; i++) {
            PointDistance element = pq.poll();
            int x = element.x;
            int y = element.y;
            result[i] = new int[]{x, y};
//             System.out.println(x + " " + y);
        }
        return result;
    }

    /**
     * Returns true if all tests pass. Add your own tests here!
     */
    public static boolean doTestsPass() {
        boolean result = true;
        int[][] r = kClosest(new int[][]{{1, 3}, {-2, 2}}, 1);
        result &= r.length == 1 && r[0][0] == -2 && r[0][1] == 2;
        // TODO: add more tests (k = n, origin, large coordinates ...)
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
