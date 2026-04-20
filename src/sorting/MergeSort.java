package sorting;

import java.util.Arrays;

public class MergeSort implements Sorter {
    @Override
    public void sort(int[] arr) {
        if (arr == null || arr.length < 2) return;
        recursiveSort(arr, 0, arr.length - 1);
    }

    private void recursiveSort(int[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            recursiveSort(arr, left, mid);
            recursiveSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    private void merge(int[] arr, int left, int mid, int right) {
        int[] L = Arrays.copyOfRange(arr, left, mid + 1);
        int[] R = Arrays.copyOfRange(arr, mid + 1, right + 1);

        int i = 0, j = 0, k = left;
        while (i < L.length && j < R.length) {
            arr[k++] = (L[i] <= R[j]) ? L[i++] : R[j++];
        }
        while (i < L.length) arr[k++] = L[i++];
        while (j < R.length) arr[k++] = R[j++];
    }
}