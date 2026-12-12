// package dsa.searching.BinarySearchVariations;

/* This class contains the implementation for finding the first occurrence of an element in a sorted array using binary search. */

import java.util.Arrays;

public class FirstOccurrence {

    // using built-in methods
    public static int inBuilt_firstOccurrence(int[] arr, int target) {
        int index = Arrays.binarySearch(arr, target);
        if (index < 0)
            return -1;
        while (index > 0 && arr[index - 1] == target) {
            index--;
        }
        return index;
    }

    public static int firstOccurrence(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;
        int result = -1; // Initialize result to -1 to indicate that the target is not found
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == target) {
                result = mid;
                right = mid - 1;
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr = { 1, 2, 4, 4, 4, 4, 5, 6 };

        int target = 4;

        System.out.println(firstOccurrence(arr, target));
    }
}
