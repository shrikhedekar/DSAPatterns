package org.dsapatterns;

/*
When to Use:
When you’re working with arrays or strings
When the question asks about a range or subarray
And the size of that range is fixed (or sometimes flexible)
 */
public class SlidingWindow {

    public static void main(String [] args) {
        System.out.println("Hello and welcome to the demo of DSA Patterns!");

        // Problem: Given an array of integers, find the maximum sum of a subarray with a fixed window size.
        int [] array = {2, 1, 5, 0, 1, 2, 3, 0, 2, 1};
        int subArraySize = 2;
        int maxSum = findMaxSumSubArray(subArraySize, array);
        System.out.println("maximum sum for subarray of size "+subArraySize+" : "+maxSum);

        // Problem: Calculates the length of the longest substring without repeating characters in a string.

        String str = "abcbbcbbkhlkkmnhhgbabfds";
        int longestSubstringLength = findLongestSubstringWithoutRepeatingCharacters(str);
        System.out.println("longest substring without repeating characters : "+longestSubstringLength);

    }

    private static int findLongestSubstringWithoutRepeatingCharacters(String str) {

        // To be implemented
        return 0;
    }

    private static int findMaxSumSubArray(int subArraySize, int[] array) {

        // maxSum will keep track of maximum sum of any k-sized subarray
        int maxSum;
        // windowSum will keep track of sum of current k-sized subarray
        int windowSum = 0;
        // Calculate sum of first k-sized subarray
        for (int i = 0; i < subArraySize; i++) {
            windowSum += array[i];
        }
        // Initialize maxSum with sum of first k-sized subarray
        maxSum = windowSum;
        // Slide the window to calculate sum of remaining k-sized subarrays
        for (int i = subArraySize; i < array.length; i++) {
            // Subtract first element of previous subarray and add next element
            windowSum += array[i] - array[i - subArraySize];
            // Update maxSum if windowSum is greater
            maxSum = Math.max(maxSum, windowSum);
        }
        // return maximum sum of any k-sized subarray
        return maxSum;

    }


}
