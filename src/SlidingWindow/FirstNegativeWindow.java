package SlidingWindow;

import java.util.LinkedList;
import java.util.Queue;

public class FirstNegativeWindow {
    public static void main(String[] args) {
        int[] arr = {12, -1, -7, 8, 15, 30, 16, 28};
        int k = 3;

        int[] result = firstNegativeInWindow(arr, k);
        for (int val : result) {
            System.out.print(val + " ");
        }
    }

    //using broute force

//    public static int[] firstNegativeInWindow(int[] arr, int k) {
//        int n = arr.length;
//        int[] res = new int[n - k + 1];
//        Queue<Integer> queue = new LinkedList<>();
//
//        int i = 0, j = 0, idx = 0;
//
//        while (j < n) {
//            // Add to queue if current element is negative
//            if (arr[j] < 0) {
//                queue.add(arr[j]);
//            }
//
//            // Check if window size hit
//            if ((j - i + 1) < k) {
//                j++;
//            } else if ((j - i + 1) == k) {
//                // Add result: first negative or 0
//                if (!queue.isEmpty()) {
//                    res[idx++] = queue.peek();
//                } else {
//                    res[idx++] = 0;
//                }
//
//                // Slide the window
//                if (!queue.isEmpty() && arr[i] == queue.peek()) {
//                    queue.poll(); // remove element going out of window
//                }
//
//                i++;
//                j++;
//            }
//        }
//
//        return res;
//    }

    public static int[] firstNegativeInWindow(int[] arr, int k) {
        int n = arr.length;
        int[] res = new int[n - k + 1];

        for (int i = 0; i <= n - k; i++) {
            boolean found = false;
            for (int j = i; j < i + k; j++) {
                if (arr[j] < 0) {
                    res[i] = arr[j];
                    found = true;
                    break;
                }
            }
            if (!found) {
                res[i] = 0;
            }
        }

        return res;
    }
}
