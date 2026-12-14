import java.io.*;
import java.util.*;

public class Solution {

    /**
     * nums has n + 1 integers in 1..n, exactly one value repeated. Returns it.
     * Do not modify nums. Aim for O(1) extra space.
     * Example: findDuplicate([1,3,4,2,2]) -> 2
     */
    public static int findDuplicate(int[] nums) {
        // TODO: Implement
        
        int slow = nums[0];
        int fast = nums[0];
        while(true) {
            slow = nums[slow];
            fast = nums[nums[fast]];
            if(slow == fast) {
                break;
            }
        }
        slow = nums[0];
        while(slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }
        return slow;
//         HashSet<Integer> unique = new HashSet<>();
//         for(int n : nums) {
//             if(unique.contains(n)) {
//                 return n;
//             }
//             unique.add(n);
//         }
//         return -1;
    }

    /**
     * Returns true if all tests pass. Add your own tests here!
     */
    public static boolean doTestsPass() {
        boolean result = true;
        result &= findDuplicate(new int[]{1, 3, 4, 2, 2}) == 2;
        // TODO: add more tests ([1,1], many repeats, the largest value repeated ...)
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
