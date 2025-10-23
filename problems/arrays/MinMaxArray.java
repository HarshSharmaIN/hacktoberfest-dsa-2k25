//Program to find the minimum of the positve integers and maximum of the negative integers in an array
//Hacktoberfest 2025

// Input Handling: We take the size of the array n and the elements from the user.

// Initialization: minPositive is set to Integer.MAX_VALUE because we want any positive number to be smaller than this initially.

// maxNegative is set to Integer.MIN_VALUE so that any negative number will be larger than this initially.

// Array Traversal:

// For positive numbers, update minPositive if the current element is smaller.

// For negative numbers, update maxNegative if the current element is larger.

// Result Handling: If no positive or negative numbers exist, we handle it gracefully.

package problems.arrays;

import java.util.Scanner;

public class MinMaxArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking array input from the user
        System.out.print("Enter the number of elements in the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Initialize minPositive to a very large value
        int minPositive = Integer.MAX_VALUE;
        // Initialize maxNegative to a very small value
        int maxNegative = Integer.MIN_VALUE;

        // Traverse the array to find min positive and max negative
        for (int i = 0; i < n; i++) {
            if (arr[i] > 0) { // Check for positive numbers
                if (arr[i] < minPositive) {
                    minPositive = arr[i]; // Update min positive
                }
            } else if (arr[i] < 0) { // Check for negative numbers
                if (arr[i] > maxNegative) {
                    maxNegative = arr[i]; // Update max negative
                }
            }
        }

        // Display the results
        if (minPositive != Integer.MAX_VALUE) {
            System.out.println("Minimum positive number in the array is: " + minPositive);
        } else {
            System.out.println("No positive numbers in the array.");
        }

        if (maxNegative != Integer.MIN_VALUE) {
            System.out.println("Maximum negative number in the array is: " + maxNegative);
        } else {
            System.out.println("No negative numbers in the array.");
        }

        sc.close();
    }
}

//Sample dry run
// Enter the number of elements in the array: 6
// Enter the elements of the array:
// -3 7 -1 9 0 4
// Output
// Minimum positive number in the array is: 4
// Maximum negative number in the array is: -1


