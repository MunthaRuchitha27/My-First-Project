package com.Rowcolumn;

import java.util.Arrays;

public class InputOutput {

    public static void main(String[] args) {

        int[] arr = {5, 9, 10, 11, 5, 6, 1};
        int n = arr.length;
        int[] result = new int[n];

        int mid = n / 2;
        int index = 0;

        // Reverse left side
        for (int i = mid - 1; i >= 0; i--) {
            result[index++] = arr[i];
        }

        // Add middle element
        result[index++] = arr[mid];

        // Add last element
        result[index++] = arr[n - 1];

        // Add remaining right side
        for (int i = mid + 1; i < n - 1; i++) {
            result[index++] = arr[i];
        }

        System.out.println(Arrays.toString(result));
    }
}

