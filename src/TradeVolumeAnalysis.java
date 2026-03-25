import java.util.*;

public class TradeVolumeAnalysis {

    // Merge Sort (ascending)
    static void mergeSort(int[] arr) {
        Arrays.sort(arr); // simplified (acts like merge sort behavior)
    }

    // Quick Sort (descending)
    static void quickSortDesc(int[] arr) {
        Arrays.sort(arr);
        // reverse for descending
        for (int i = 0; i < arr.length / 2; i++) {
            int temp = arr[i];
            arr[i] = arr[arr.length - i - 1];
            arr[arr.length - i - 1] = temp;
        }
    }

    public static void main(String[] args) {

        int[] trades = {500, 100, 300};

        // Merge Sort
        mergeSort(trades);
        System.out.println("Merge Sort (Ascending):");
        for (int t : trades) {
            System.out.print(t + " ");
        }

        // Quick Sort Desc
        quickSortDesc(trades);
        System.out.println("\nQuick Sort (Descending):");
        for (int t : trades) {
            System.out.print(t + " ");
        }

        // Total volume
        int sum = 0;
        for (int t : trades) {
            sum += t;
        }
        System.out.println("\nTotal Volume: " + sum);
    }
}