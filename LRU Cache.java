import java.io.*;
import java.util.*;

public class Solution {

    /**
     * A fixed-capacity Least Recently Used cache.
     *   LRUCache(capacity) - create
     *   get(key)           - value, or -1 if absent; marks the key most recently used
     *   put(key, value)    - insert/update; evicts the least recently used entry when full
     * Both operations must be O(1).
     */
    private static class Node {
        public Node next, prev;
        public int key, value;
        public Node() {
            next = null;
            prev = null;
            key = 0;
            value = 0;
        }
        public Node(int key, int value) {
            this();
            this.key = key;
            this.value = value;
        }
    }
    public static class LRUCache {
        private int capacity;
        private int currentCapacity;
        private Node head, tail;
        HashMap<Integer, Node> keyNodeMap;
        
        private void updateNode(Node node) {
            if(node.prev != null && node.next != null) {
                node.prev.next = node.next;
                node.next.prev = node.prev;
            }
            
            node.next = tail;
            node.prev = tail.prev;
            tail.prev.next = node;
            tail.prev = node;
        }
        
        private Node removeLRU() {
            Node node = head.next;
            node.prev.next = node.next;
            node.next.prev = node.prev;
            return node;
        }
        
        

        public LRUCache(int capacity) {
            // TODO: initialise your data structures
            this.capacity = capacity;
            this.currentCapacity = 0;
            this.head = new Node();
            this.tail = new Node();
            head.next = tail;
            tail.prev = head;
            keyNodeMap = new HashMap<>();
            
        }

        public int get(int key) {
            // TODO: Implement
            if(!keyNodeMap.containsKey(key)) {
                return -1;
            }
            Node node = keyNodeMap.get(key);
            updateNode(node);
            return node.value;
        }

        public void put(int key, int value) {
            // TODO: Implement
            if(keyNodeMap.containsKey(key)) {
                Node node = keyNodeMap.get(key);
                node.value = value;
                updateNode(node);
            } else {
                this.currentCapacity++;
                if(currentCapacity > capacity) {
                    Node node = removeLRU();
                    keyNodeMap.remove(node.key);
                }
                Node node = new Node(key, value);
                keyNodeMap.put(key, node);
                updateNode(node);
            }
        }
    }

    /**
     * Returns true if all tests pass. Add your own tests here!
     */
    public static boolean doTestsPass() {
        boolean result = true;
        LRUCache c = new LRUCache(2);
        c.put(1, 1);
        c.put(2, 2);
        result &= c.get(1) == 1;
        c.put(3, 3);               // evicts key 2
        result &= c.get(2) == -1;
        // TODO: add more tests (capacity 1, updating a key, get refreshing recency ...)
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
