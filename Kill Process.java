import java.io.*;
import java.util.*;

public class Solution {

    /**
     * pid.get(i) is a process id, ppid.get(i) is its parent's id (0 = root).
     * Returns all processes killed when `kill` is killed (it and all its descendants), any order.
     * Example: pid=[1,3,10,5], ppid=[3,0,5,3], kill=5 -> [5, 10]
     */
    public static List<Integer> killProcess(List<Integer> pid, List<Integer> ppid, int kill) {
        // TODO: Implement
        HashMap<Integer, List<Integer>> parentToChildMap = new HashMap<>();
        for(int i = 0; i < ppid.size(); i++) {
            parentToChildMap.computeIfAbsent(ppid.get(i), ppidKey -> new ArrayList<>()).add(pid.get(i));
        }
        
        List<Integer> returnList = new ArrayList<>();
        Queue<Integer> bfsQ = new LinkedList<>();
        bfsQ.offer(kill);
        
        while(bfsQ.size() > 0) {
            int currentProcess = bfsQ.poll();
            returnList.add(currentProcess);
            if(parentToChildMap.containsKey(currentProcess)) {
                for(int child : parentToChildMap.get(currentProcess)) {
                    bfsQ.offer(child);
                }
            }
            
        }
        return returnList;
    }

    /**
     * Returns true if all tests pass. Add your own tests here!
     */
    public static boolean doTestsPass() {
        boolean result = true;
        List<Integer> r = killProcess(Arrays.asList(1, 3, 10, 5), Arrays.asList(3, 0, 5, 3), 5);
        Collections.sort(r);
        result &= r.equals(Arrays.asList(5, 10));
        // TODO: add more tests (kill the root, kill a leaf, deep trees ...)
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
