// Program to reverse an array in Java

import java.util.Arrays;

public class ReverseArray {

    public static void main(String[] args) {

        // Sample input array
        int[] arr = {1, 2, 3, 4, 5};

        System.out.println("Original array: " + Arrays.toString(arr));

        // Two pointers: start at the beginning, end at the last element
        int start = 0;
        int end = arr.length - 1;

        // Swap elements while start pointer is less than end pointer
        while (start < end) {
            // Temporary variable to store the start element
            int temp = arr[start];

            // Swap start and end elements
            arr[start] = arr[end];
            arr[end] = temp;

            // Move pointers toward the center
            start++;
            end--;
        }

        System.out.println("Reversed array: " + Arrays.toString(arr));
    }
}
