import java.io.*;
import java.util.*;

public class Solution {

    /**
     * immediateParent maps child -> parent for a forest of trees.
     * Returns the root id of the largest tree (most nodes);
     * on ties returns the smallest root id; returns -1 for an empty map.
     * Example: {1->2, 3->4} -> 2
     */
    public static int largestTree(Map<Integer, Integer> immediateParent) {
        // TODO: Implement
        if(immediateParent == null || immediateParent.size() == 0) {
            return -1;
        }
        HashMap<Integer, List<Integer>> parentChildMap = new HashMap<>();
        for(Map.Entry<Integer, Integer> entry : immediateParent.entrySet()) {
            int child = entry.getKey();
            int parent = entry.getValue();
            parentChildMap.computeIfAbsent(parent, k -> new ArrayList<>())
                .add(child);
        }
        HashMap<Integer, Integer> nodeSizeMap = new HashMap<>();
        
        HashSet<Integer> visited = new HashSet<>();
        int result = 0;
        int rootId = Integer.MAX_VALUE;
        for(Map.Entry<Integer, List<Integer>> entry : parentChildMap.entrySet()) {
            int currentSize = 0;
            Queue<Integer> q = new LinkedList<>();
            if(!visited.contains(entry.getKey())) {
                q.offer(entry.getKey());
            }
            
            while(q.size() > 0) {
                int currentNode = q.poll();
                visited.add(currentNode);
                currentSize++;
                if(parentChildMap.containsKey(currentNode)) {
                    for(int child : parentChildMap.get(currentNode)) {
                        if(!visited.contains(child)) {
                            q.offer(child);
                        } else {
                            if(nodeSizeMap.containsKey(child)) {
                                currentSize += nodeSizeMap.get(child);
                            }
                        }
                    }
                }
            }
            nodeSizeMap.put(entry.getKey(), currentSize);
            if(result < currentSize) {
                result = currentSize;
            }
        }
        for(Map.Entry<Integer, Integer> entry : nodeSizeMap.entrySet()) {
            if(entry.getValue() == result) {
                rootId = Math.min(rootId, entry.getKey());
            }
        }
        
        return rootId;
    }

    /**
     * Returns true if all tests pass. Add your own tests here!
     */
    public static boolean doTestsPass() {
        boolean result = true;
        Map<Integer, Integer> m1 = new HashMap<>();
        m1.put(1, 2);
        m1.put(3, 4);
        Map<Integer, Integer> m2 = new HashMap<>();
        m2.put(1, 2);
        m2.put(3, 2);
        m2.put(4, 5);
        Map<Integer, Integer> m3 = new HashMap<>();
        m3.put(100, 50);
        m3.put(101, 50);
        m3.put(7, 8);
        m3.put(9, 8);
        result &= largestTree(m1) == 2;
        result &= largestTree(m2) == 2;
        result &= largestTree(m3) == 8;
        // TODO: add more tests (bigger tree, ties, empty map ...)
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
