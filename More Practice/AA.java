import java.util.Arrays;

public class SimpleMergeSort {

    public static void main(String[] args) {
        int[] cards = {4, 2, 7, 1};

        // Start the sorting process for the whole hand of cards
        mergeSort(cards, 0, cards.length - 1);

        // Print the final sorted result
        System.out.println(Arrays.toString(cards));
    }

    // PHASE 1: SPLITTING (Tearing the piles in half until single cards remain)
    static void mergeSort(int[] arr, int start, int end) {
        // Base case: If the pile has 1 or 0 cards, it's already sorted. Stop splitting!
        if (start >= end) {
            return;
        }

        // Find the middle of the pile
        int mid = start + (end - start) / 2;

        // Split & sort the Left pile
        mergeSort(arr, start, mid);

        // Split & sort the Right pile
        mergeSort(arr, mid + 1, end);

        // PHASE 2: MERGING (Glue the two sorted piles back together)
        merge(arr, start, mid, end);
    }

    // PHASE 2 DETAIL: MERGING TWO PILES
    static void merge(int[] arr, int start, int mid, int end) {
        // A temporary spare table to hold our merged cards in order
        int[] temp = new int[end - start + 1];

        int i = start;     // Pointer for the front of the Left pile
        int j = mid + 1;   // Pointer for the front of the Right pile
        int k = 0;         // Pointer for our temporary table

        // Step 1: Compare front cards from both piles and take the smaller one
        while (i <= mid && j <= end) {
            if (arr[i] <= arr[j]) {
                temp[k] = arr[i]; // Left card is smaller
                i++;
            } else {
                temp[k] = arr[j]; // Right card is smaller
                j++;
            }
            k++;
        }

        // Step 2: If the Left pile has leftover cards, sweep them into temp
        while (i <= mid) {
            temp[k] = arr[i];
            i++;
            k++;
        }

        // Step 3: If the Right pile has leftover cards, sweep them into temp
        while (j <= end) {
            temp[k] = arr[j];
            j++;
            k++;
        }

        // Step 4: Copy the nicely sorted temp table back into our original array
        for (int x = 0; x < temp.length; x++) {
            arr[start + x] = temp[x];
        }
    }
}