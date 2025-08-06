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

        int [] array = {2, 1, 5, 0, 1, 2, 3, 0, 2, 1};

        for (int i = 0; i < array.length; i++) {
            System.out.println("element at index "+i+" : " + array[i]);
        }


    }
}
