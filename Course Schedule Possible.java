import java.io.*;
import java.util.*;

public class Solution {

    /**
     * Returns true if every course can be finished given the prerequisites.
     * Each prerequisite is {course, first}: finish 'first' before 'course'.
     * Example: canFinish(2, [[1,0]]) -> true; canFinish(2, [[1,0],[0,1]]) -> false
     */
    public static boolean canFinish(int numCourses, int[][] prerequisites) {
        // TODO: Implement
        HashMap<Integer, Integer> indegree = new HashMap<>();
        HashMap<Integer, List<Integer>> dependeeList = new HashMap<>();
        Queue<Integer> q = new LinkedList<>();
        int numCompleted = 0;
        for(int i = 0; i < numCourses; i++) {
            indegree.put(i, 0);
        }
        for(int[] pre : prerequisites) {
            int dependantCourse = pre[0];
            int dependeeCourse = pre[1];
            indegree.merge(dependeeCourse, 1, Integer::sum);
//             System.out.println("Adding to list " + dependantCourse + "\tkey" + dependeeCourse);
            dependeeList.computeIfAbsent(dependantCourse, k -> new ArrayList<>()).add(dependeeCourse);
            
        }
        
        for(Map.Entry<Integer, Integer> entry : indegree.entrySet()) {
            if(entry.getValue() == 0) {
                q.offer(entry.getKey());
            }
        }
        
        while(q.size() > 0) {
            int courseCompleted = q.poll();
            numCompleted++;
//             System.out.println(courseCompleted);
            if(dependeeList.containsKey(courseCompleted)) {
                for(int dependantCourse : dependeeList.get(courseCompleted)) {
                    indegree.merge(dependantCourse, -1, Integer::sum);
                    if(indegree.get(dependantCourse) == 0) {
                        q.offer(dependantCourse);
                    }
                }
            }
        }
        
        return numCompleted == numCourses;
    }

    /**
     * Returns true if all tests pass. Add your own tests here!
     */
    public static boolean doTestsPass() {
        boolean result = true;
        result &= canFinish(2, new int[][]{{1, 0}});
//         result &= !canFinish(2, new int[][]{{1, 0}, {0, 1}});
        // TODO: add more tests (disconnected cycle, self prerequisite, no rules ...)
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
