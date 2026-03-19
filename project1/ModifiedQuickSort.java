public class ModifiedQuickSort {
    private static final int subProblemSize = 20;

    public static void sort(int[] arr) {
        modifiedQuickSort(arr, 0, arr.length - 1);
    }

    private static void modifiedQuickSort(int[] arr, int left, int right) {
        if (right - left <= subProblemSize) {
            insertionSort(arr, left, right);
        } else {
            int pivotIndex = medianOfThree(arr, left, right);
            int pivotNewIndex = partition(arr, left, right, pivotIndex);
            modifiedQuickSort(arr, left, pivotNewIndex - 1);
            modifiedQuickSort(arr, pivotNewIndex + 1, right);
        }
    }

    private static int partition(int[] arr, int left, int right, int pivotIndex) {
        int pivotValue = arr[pivotIndex];
        swap(arr, pivotIndex, right);
        int storeIndex = left;
        for (int i = left; i < right; i++) {
            if (arr[i] < pivotValue) {
                swap(arr, i, storeIndex);
                storeIndex++;
            }
        }
        swap(arr, storeIndex, right);
        return storeIndex;
    }

    private static int medianOfThree(int[] arr, int left, int right) {
        int mid = (left + right) / 2;
        if (arr[left] > arr[mid]) {
            swap(arr, left, mid);
        }
        if (arr[left] > arr[right]) {
            swap(arr, left, right);
        }
        if (arr[mid] > arr[right]) {
            swap(arr, mid, right);
        }
        return mid;
    }

    private static void insertionSort(int[] arr, int left, int right) {
        for (int j = left + 1; j <= right; j++) {
            int key = arr[j];
            int i = j - 1;
            while (i >= left && arr[i] > key) {
                arr[i + 1] = arr[i];
                i--;
            }
            arr[i + 1] = key;
        }
    }

    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
