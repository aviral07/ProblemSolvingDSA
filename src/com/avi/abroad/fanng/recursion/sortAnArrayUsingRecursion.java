package com.avi.abroad.fanng.recursion;

public class sortAnArrayUsingRecursion {

    public static void main(String[] args) {
        int[] arr = {5, 1, 7, 3, 9, 2, 7};

        // Initial call should be with the last index to sort the whole array
        sortArr(arr, arr.length - 1);

        // You might want to print the sorted array here to verify
        for (int i : arr) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

    // 'lastIndex' is the index of the element to be inserted into the sorted sub-array arr[0...lastIndex-1]
    public static void sortArr(int[] arr, int lastIndex) {
        // Base case: if we are at the first element (index 0), it's already sorted
        if (lastIndex == 0) {
            return;
        }

        // Recursively sort the sub-array arr[0...lastIndex-1]
        sortArr(arr, lastIndex - 1);

        // Store the element at 'lastIndex' to be inserted
        int val = arr[lastIndex];

        // Insert 'val' into its correct position in the sorted sub-array arr[0...lastIndex-1]
        // The 'insertIntoArr' method will start comparing from 'lastIndex - 1'
        insertIntoArr(arr, lastIndex - 1, val);
    }

    // 'currentSortedEndIndex' is the index of the last element of the already sorted sub-array.
    // 'val' is the element to be inserted.
    public static void insertIntoArr(int[] arr, int currentSortedEndIndex, int val) {
        // Base Case 1: If we've shifted all elements and 'val' needs to go at the very beginning (index 0)
        if (currentSortedEndIndex < 0) {
            arr[0] = val;
            return;
        }

        // Base Case 2: If the element at 'currentSortedEndIndex' is less than or equal to 'val',
        // then 'val' has found its correct position at 'currentSortedEndIndex + 1'.
        if (arr[currentSortedEndIndex] <= val) {
            arr[currentSortedEndIndex + 1] = val;
            return;
        }

        // Recursive Step: If arr[currentSortedEndIndex] is greater than 'val',
        // shift arr[currentSortedEndIndex] to the right (to currentSortedEndIndex + 1)
        // and continue checking with the next element to the left.
        arr[currentSortedEndIndex + 1] = arr[currentSortedEndIndex];
        insertIntoArr(arr, currentSortedEndIndex - 1, val);
    }
}