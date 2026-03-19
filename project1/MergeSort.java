public class MergeSort {
    public static void sort(int[] arr) {
        if (arr.length > 1) {
            mergeSort(arr, 0, arr.length - 1);
        }
    }

    private static void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    private static void merge(int[] arr, int left, int mid, int right) {
        int leftSize = mid - left + 1;
        int rightSize = right - mid;

        int[] L = new int[leftSize];
        int[] R = new int[rightSize];

        System.arraycopy(arr, left, L, 0, leftSize);
        System.arraycopy(arr, mid + 1, R, 0, rightSize);

        int i = 0, j = 0, k = left;
        while (i < leftSize && j < rightSize) {
            if (L[i] <= R[j]) {
                arr[k++] = L[i++];
            } else {
                arr[k++] = R[j++];
            }
        }
        while (i < leftSize) {
            arr[k++] = L[i++];
        }
        while (j < rightSize) {
            arr[k++] = R[j++];
        }
    }
}
