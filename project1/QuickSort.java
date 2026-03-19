import java.util.Random;

public class QuickSort {
    private static final Random rand = new Random();

    public static void sort(int[] arr) {
        quickSort(arr, 0, arr.length - 1);
    }

    private static void quickSort(int[] arr, int left, int right) {
        if (left >= right) return;

        int pivotIndex = left + rand.nextInt(right - left + 1);
        int pivot = arr[pivotIndex];

        int[] equalBounds = partition(arr, left, right, pivot);
        int lessEnd = equalBounds[0];
        int greaterStart = equalBounds[1];

        quickSort(arr, left, lessEnd - 1);
        quickSort(arr, greaterStart + 1, right);
    }

    private static int[] partition(int[] arr, int left, int right, int pivot) {
        int less = left;
        int greater = right;
        int current = left;

        while (current <= greater) {
            if (arr[current] < pivot) {
                swap(arr, current, less);
                current++;
                less++;
            } else if (arr[current] > pivot) {
                swap(arr, current, greater);
                greater--;
            } else {
                current++;
            }
        }
        return new int[]{less, greater};
    }

    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
