import java.io.*;
import java.util.*;

public class Solution {

    /**
     * Returns the best (floor) average score of any student.
     * scores[i] = {studentName, testScore}; empty input -> 0.
     * Example: {{"Bobby","87"},{"Charles","100"},{"Eric","64"},{"Charles","22"}} -> 87
     */
    public static int bestAverageGrade(String[][] scores) {
        // TODO: Implement
        if(scores == null || scores.length == 0) return 0;
        HashMap<String, Double> studentAverageMap = new HashMap<>();
        HashMap<String, Integer> studentTestsFrequencyMap = new HashMap<>();
        int maxScore = Integer.MIN_VALUE;
        
        for(String[] score : scores) {
            String name = score[0];
            String scoreString = score[1];
            int scoreInt = Integer.parseInt(scoreString);
            
            studentTestsFrequencyMap.merge(name, 1, Integer::sum);
            int currentFrequency = studentTestsFrequencyMap.get(name);
            
            double currentAvg = studentAverageMap.getOrDefault(name, 0.0);
            currentAvg = (currentAvg * (currentFrequency - 1) + scoreInt) / currentFrequency;
            studentAverageMap.put(name, currentAvg);
        }
        for(Map.Entry<String, Double> entry : studentAverageMap.entrySet()) {
            String name = entry.getKey();
            double avg = entry.getValue();
            if(avg > maxScore) {
                maxScore = (int) Math.floor(avg);
            }
        }
        return maxScore;
    }

    /**
     * Returns true if all tests pass. Add your own tests here!
     */
    public static boolean doTestsPass() {
        boolean result = true;
        String[][] tc1 = {{"Bobby", "87"}, {"Charles", "100"}, {"Eric", "64"}, {"Charles", "22"}};
        result &= bestAverageGrade(tc1) == 87;
        // TODO: add more tests (empty, negatives, floor of -2.5 ...)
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
