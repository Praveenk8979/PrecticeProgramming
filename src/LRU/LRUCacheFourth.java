package LRU;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

public class LRUCacheFourth {
    //using Queue & HashMap
    private final int capacity;
    private final Map<Integer, Integer> map;
    private final Queue<Integer> usage;

    public LRUCacheFourth(int capacity) {
        this.capacity = capacity;
        this.map = new HashMap<>();
        this.usage = new LinkedList<>();
    }

    public int get(int key) {
        if (!map.containsKey(key)) return -1;

        // Reorder usage
        usage.remove(key);
        usage.offer(key);
        return map.get(key);
    }

    public void put(int key, int value) {
        if (map.containsKey(key)) {
            usage.remove(key);
        } else if (map.size() == capacity) {
            int oldest = usage.poll();
            map.remove(oldest);
        }

        usage.offer(key);
        map.put(key, value);
    }

    public void printCache() {
        System.out.print("Cache: ");
        for (int key : usage) {
            System.out.print("[" + key + "=" + map.get(key) + "] ");
        }
        System.out.println();
    }
}
