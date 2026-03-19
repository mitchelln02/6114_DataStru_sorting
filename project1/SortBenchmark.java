import java.util.Arrays;
import java.util.Random;

public class SortBenchmark {
    private static final int[] SIZES = new int[]{
        1000, 2000, 3000, 4000, 5000, 10000, 20000, 40000,
        50000, 60000, 80000, 90000, 100000
    };
    private static final int RUNS = 5;
    private static final Random random = new Random();

    public static void main(String[] args) {
        String[] algorithms = new String[]{
            "InsertionSort",
            "MergeSort",
            "HeapSort",
            "QuickSort",
            "ModifiedQuickSort"
        };

        for (int size : SIZES) {
            int[] randomArray = generateRandomArray(size);
            int[] sortedArray = generateSortedArray(size);
            int[] reversedArray = generateReverseArray(size);

            benchmarkCase("Random", randomArray, algorithms);
            benchmarkCase("Sorted", sortedArray, algorithms);
            benchmarkCase("Reversed", reversedArray, algorithms);
        }
    }

    private static void benchmarkCase(String caseType, int[] inputArray, String[] algorithms) {
        for (String algorithm : algorithms) {
            long totalTime = 0L;

            for (int run = 0; run < RUNS; run++) {
                int[] copy = Arrays.copyOf(inputArray, inputArray.length);
                long start = System.nanoTime();
                runSort(algorithm, copy);
                long end = System.nanoTime();
                totalTime += (end - start);
            }

            double avgTimeMs = (double) totalTime / (RUNS * 1_000_000.0);
            System.out.printf("%d,%s,%s,%.3f\n",
                    inputArray.length, caseType, algorithm, avgTimeMs);
        }
    }

    private static void runSort(String algorithm, int[] array) {
        switch (algorithm) {
            case "InsertionSort":
                InsertionSort.sort(array);
                break;
            case "MergeSort":
                MergeSort.sort(array);
                break;
            case "HeapSort":
                HeapSort.sort(array);
                break;
            case "QuickSort":
                QuickSort.sort(array);
                break;
            case "ModifiedQuickSort":
                ModifiedQuickSort.sort(array);
                break;
        }
    }

    private static int[] generateRandomArray(int size) {
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = random.nextInt(size * 10);
        }
        return array;
    }

    private static int[] generateSortedArray(int size) {
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = i;
        }
        return array;
    }

    private static int[] generateReverseArray(int size) {
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = size - i - 1;
        }
        return array;
    }
}
