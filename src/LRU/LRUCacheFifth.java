package LRU;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Stack;

public class LRUCacheFifth<T> {
    //Using HashSet & LinkedList
    private final LinkedList<T> stack;
    private final HashSet<T> set;

    public LRUCacheFifth() {
        this.stack = new LinkedList<>();
        this.set = new HashSet<>();
    }

    // Push: if exists, move to top; else push new
    public void push(T value) {
        if (set.contains(value)) {
            stack.remove(value); // O(n)
        } else {
            set.add(value);
        }
        stack.addLast(value); // Top of stack
    }

    // Pop the top element
    public T pop() {
        if (stack.isEmpty()) return null;
        T top = stack.removeLast();
        set.remove(top);
        return top;
    }

    // Check if element exists
    public boolean contains(T value) {
        return set.contains(value);
    }

    // Get size
    public int size() {
        return stack.size();
    }

    // For debugging
    public void printStack() {
        System.out.println("Stack (bottom → top): " + stack);
    }
}
