import searching.LinearSearch;
import sorting.Sorter;
import sorting.BubbleSort;
import sorting.MergeSort;
import searching.Searcher;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] data = {38, 27, 43, 3, 9, 82, 10};

        System.out.println("Demonstration of sorting algorithms");
        System.out.println("Initial array: " + Arrays.toString(data));

        // Bubble Sort
        Sorter bubbleSorter = new BubbleSort();
        int[] bubbleData = data.clone();
        bubbleSorter.sort(bubbleData);
        System.out.println("Bubble Sort result: " + Arrays.toString(bubbleData));

        // Merge Sort
        Sorter mergeSorter = new MergeSort();
        int[] mergeData = data.clone();
        mergeSorter.sort(mergeData);
        System.out.println("Merge Sort result:  " + Arrays.toString(mergeData));

        System.out.println("\nDemonstration of search algorithms");

        // Linear Search
        Searcher searcher = new LinearSearch();
        int target = 9;
        int index = searcher.search(mergeData, target);

        System.out.println("Searching for number: " + target);
        if (index != -1) {
            System.out.println("Result: Element found at index " + index);
        } else {
            System.out.println("Result: Element not found");
        }
    }
}