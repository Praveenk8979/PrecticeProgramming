package LRU;

import java.util.ArrayList;
import java.util.List;

public class LRUCacheSix {
    //using broute force usign linked list
    private final int capacity;
    private final List<Entry> cache;

    class Entry {
        int key, value;

        Entry(int k, int v) {
            key = k;
            value = v;
        }
    }

    public LRUCacheSix(int capacity) {
        this.capacity = capacity;
        this.cache = new ArrayList<>();
    }

    public int get(int key) {
        for (int i = 0; i < cache.size(); i++) {
            Entry entry = cache.get(i);
            if (entry.key == key) {
                // Move to front (most recently used)
                cache.remove(i);
                cache.add(0, entry);
                return entry.value;
            }
        }
        return -1;
    }

    public void put(int key, int value) {
        // Check if key already exists
        for (int i = 0; i < cache.size(); i++) {
            Entry entry = cache.get(i);
            if (entry.key == key) {
                cache.remove(i); // remove old
                break;
            }
        }

        // If capacity full, remove least recently used (end)
        if (cache.size() == capacity) {
            cache.remove(cache.size() - 1);
        }

        // Add new to front
        cache.add(0, new Entry(key, value));
    }

    public void printCache() {
        System.out.print("Cache: ");
        for (Entry entry : cache) {
            System.out.print("[" + entry.key + "=" + entry.value + "] ");
        }
        System.out.println();
    }
}
