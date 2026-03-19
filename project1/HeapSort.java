import java.util.PriorityQueue;

public class HeapSort {
    public static void sort(int[] arr) {
        PriorityQueue<Integer> heap = new PriorityQueue<>();
        for (int value : arr) {
            heap.add(value);
        }
        for (int i = 0; i < arr.length; i++) {
            arr[i] = heap.poll();
        }
    }
}
