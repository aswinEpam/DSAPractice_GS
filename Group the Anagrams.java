import java.io.*;
import java.util.*;

public class Solution {

    /**
     * Groups words that are anagrams of each other (order of groups and words does not matter).
     * Example: groupAnagrams(["eat","tea","tan","ate","nat","bat"]) -> [[eat,tea,ate],[tan,nat],[bat]]
     */
    public static List<List<String>> groupAnagrams(String[] words) {
        // TODO: Implement
        HashMap<String, List<String>> codeStringMap = new HashMap<>();
        List<List<String>> result = new ArrayList<>();
        for(int i = 0; i < words.length; i++) {
            String word = words[i];
            char[] wordCharArray = word.toCharArray();
            Arrays.sort(wordCharArray);
            codeStringMap.computeIfAbsent(new String(wordCharArray), 
                                         k -> new ArrayList<>()).add(word);
        }
        for(Map.Entry<String, List<String>> entry : codeStringMap.entrySet()) {
            result.add(entry.getValue());
        }
        return result;
    }

    /**
     * Returns true if all tests pass. Add your own tests here!
     */
    public static boolean doTestsPass() {
        boolean result = true;
        result &= groupAnagrams(new String[]{"a"}).size() == 1;
        // TODO: add more tests (empty string, duplicates, no anagrams ...)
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
