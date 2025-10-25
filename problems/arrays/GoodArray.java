package problems.arrays;

/**
 * Given an array of positive integers, determine if it is "good".
 * 
 * An array is "good" if it is possible to select some subset of numbers,
 * multiply each element by an integer, and sum them to obtain 1.
 * 
 * Approach:
 * - By Bézout's Identity, a linear combination of integers can yield their GCD.
 * - If gcd(nums) = 1, then the array is "good" (we can get 1 as a sum).
 * - If gcd(nums) > 1, then any combination will be divisible by gcd, so cannot get 1.
 */
public class GoodArray {

    /**
     * Checks if the array is good.
     * 
     * @param nums array of positive integers
     * @return true if array is good, false otherwise
     */
    public boolean isGoodArray(int[] nums) {
        int gcd = nums[0];

        for (int num : nums) {
            gcd = gcd(gcd, num);

            // Early exit: if GCD becomes 1, array is good
            if (gcd == 1) return true;
        }

        return gcd == 1;
    }

    /**
     * Computes GCD of two numbers using the Euclidean algorithm.
     * 
     * @param a first number
     * @param b second number
     * @return GCD of a and b
     */
    private int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    // Optional main method for quick testing
    public static void main(String[] args) {
        GoodArray ga = new GoodArray();
        int[] nums1 = {3, 5, 7};
        int[] nums2 = {2, 4, 6};

        System.out.println("Array {3,5,7} is good? " + ga.isGoodArray(nums1)); // true
        System.out.println("Array {2,4,6} is good? " + ga.isGoodArray(nums2)); // false
    }
}
