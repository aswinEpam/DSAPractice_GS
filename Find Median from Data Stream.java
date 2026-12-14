import java.io.*;
import java.util.*;

public class Solution {

    /**
     * Finds the median of a stream of integers.
     *   addNum(num)  - add a number from the stream
     *   findMedian() - median of everything added so far
     * Example: add 1, add 2 -> 1.5; add 3 -> 2.0
     */
    public static class MedianFinder {
        PriorityQueue<Long> minHeap;
        PriorityQueue<Long> maxHeap;
        int currentSize;

        public MedianFinder() {
            // TODO: initialise your data structures
            minHeap = new PriorityQueue<>();
            maxHeap = new PriorityQueue<>(Collections.reverseOrder());
            currentSize = 0;
        }

        public void addNum(int n) {
            // TODO: Implement
            long num = n;
            if(maxHeap.size() == 0 || num < maxHeap.peek()) {
                maxHeap.add(num);
            } else {
                minHeap.add(num);
            }
            
            if(maxHeap.size() > minHeap.size() + 1) {
                minHeap.add(maxHeap.poll());
            } else if(minHeap.size() > maxHeap.size()) {
                maxHeap.add(minHeap.poll());
            }
            currentSize++;
        }

        public double findMedian() {
            // TODO: Implement
            double retVal = currentSize % 2 == 0 ? ((double)(maxHeap.peek() + minHeap.peek())) / 2 :
maxHeap.peek();
            System.out.println(retVal);
            return retVal;
        }
    }

    /**
     * Returns true if all tests pass. Add your own tests here!
     */
    public static boolean doTestsPass() {
        boolean result = true;
        MedianFinder mf = new MedianFinder();
        mf.addNum(1);
        mf.addNum(2);
        result &= mf.findMedian() == 1.5;
        mf.addNum(3);
        result &= mf.findMedian() == 2.0;
        // TODO: add more tests (negatives, duplicates, single element ...)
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
