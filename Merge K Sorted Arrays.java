import java.io.*;
import java.util.*;

public class Solution {

    /**
     * Merges k individually sorted arrays into one sorted array.
     * Example: mergeSorted([[1,4,5],[1,3,4],[2,6]]) -> [1,1,2,3,4,4,5,6]
     */
    public static int[] mergeSorted(int[][] lists) {
        // TODO: Implement
        if(lists == null || lists.length == 0) {
            return new int[0];
        }
        record Element(int i, int j, int value) {}
        PriorityQueue<Element> pq = new PriorityQueue<>(Comparator.comparingInt(Element::value));
        List<Integer> returnList = new ArrayList<>();
        for(int i = 0; i < lists.length; i++) {
            if(lists[i].length > 0) {
                pq.offer(new Element(i, 0, lists[i][0]));
            }
        }
        while(pq.size() > 0) {
            Element top = pq.poll();
            int i = top.i;
            int j = top.j;
            int value = top.value;
            returnList.add(value);
            if(j + 1 < lists[i].length) {
                pq.offer(new Element(i, j + 1, lists[i][j + 1]));
            }
        }
        int[] returnArray = new int[returnList.size()];
        for(int i = 0; i < returnList.size(); i++) {
            returnArray[i] = returnList.get(i);
        }
        return returnArray;
    }

    /**
     * Returns true if all tests pass. Add your own tests here!
     */
    public static boolean doTestsPass() {
        boolean result = true;
        result &= Arrays.equals(mergeSorted(new int[][]{{1, 4, 5}, {1, 3, 4}, {2, 6}}), new int[]{1, 1, 2, 3, 4, 4, 5, 6});
        result &= Arrays.equals(mergeSorted(new int[][]{{}, {3}, {}, {1, 2}}), new int[]{1, 2, 3});
        result &= Arrays.equals(mergeSorted(new int[][]{{}, {}, {}, {}}), new int[]{});
        // TODO: add more tests (empty lists, no lists, negatives ...)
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
