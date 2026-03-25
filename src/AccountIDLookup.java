import java.util.*;

public class AccountIDLookup {

    // Linear Search (first occurrence)
    static int linearSearch(String[] arr, String target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].equals(target)) {
                return i;
            }
        }
        return -1;
    }

    // Binary Search
    static int binarySearch(String[] arr, String target) {
        int low = 0, high = arr.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            int cmp = arr[mid].compareTo(target);

            if (cmp == 0) return mid;
            else if (cmp < 0) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    public static void main(String[] args) {

        String[] accounts = {"accB", "accA", "accB", "accC"};

        // Linear Search
        int index1 = linearSearch(accounts, "accB");
        System.out.println("Linear Search (first accB): " + index1);

        // Sort for Binary Search
        Arrays.sort(accounts);

        // Binary Search
        int index2 = binarySearch(accounts, "accB");
        System.out.println("Binary Search (accB): " + index2);

        // Count occurrences
        int count = 0;
        for (String acc : accounts) {
            if (acc.equals("accB")) count++;
        }

        System.out.println("Count of accB: " + count);
    }
}