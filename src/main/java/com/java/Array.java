package com.java;

import java.util.Arrays;

public class Array {
    public static void main(String[] args) {
        // printAllArray();
        // sumOfArray();
        // averageOfArray();
        // largestElementOfArray();
        // smallestElementOfArray();
        // evenOddNumbersInArray();
        // linearSearch();
        // reverseNumberWithNewArray();
        // reverseNumberWithoutNewArray();
        // reverseStringWithoutNewArray();
        // ascSortWithoutBuiltInMethod();
        // descSortWithoutBuiltInMethod();
        // sortWithBuiltInMethod();
        // secondLargetElementInArray();
        // secondSmallestElementInArray();
        // duplicatesInArray();
    }

    // 1. Print all array elements
    public static void printAllArray() {
        int[] arr = { 10, 20, 30, 40, 50 };
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }

    // 2. Find sum of array elements
    public static void sumOfArray() {
        int[] arr = { 10, 20, 30, 40, 50 };
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        System.out.println("Sum of Array: " + sum);
    }

    // 3. Find average of array elements
    public static void averageOfArray() {
        int[] arr = { 10, 20, 30, 40, 50 };
        double avg = 0;
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        avg = sum / arr.length;
        System.out.println("Average: " + avg);

    }

    // 4. Find largest element
    public static void largestElementOfArray() {
        int[] arr = { 10, 50, 30, 80, 20 };
        int max = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        System.out.println("Largest element: " + max);
    }

    // 5. Find smallest element
    public static void smallestElementOfArray() {
        int[] arr = { 10, 50, 30, 80, 20 };
        int min = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        System.out.println("Smallest element: " + min);
    }

    // 6. Count even and odd numbers
    public static void evenOddNumbersInArray() {
        int[] arr = { 20, 11, 33, 54, 77, 80 };
        int even = 0;
        int odd = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                even++;
            } else
                odd++;
        }
        System.out.println("Count of even elements: " + even);
        System.out.println("Count of odd elements: " + odd);

    }

    // 7. Search an element using Linear Search
    public static void linearSearch() {
        int[] arr = { 10, 30, 50, 60, 20 };
        int target = 50;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                System.out.println("Element found at index: " + i);
                break;
            }
        }
    }

    // 8. Reverse number array using a new array
    public static void reverseNumberWithNewArray() {
        int[] arr = { 10, 20, 30, 40, 50 };
        int[] rev = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            /*
             * Because array indexing starts at 0. The last valid index is arr.length - 1.
             * Using arr.length - i would cause ArrayIndexOutOfBoundsException
             */
            rev[i] = arr[arr.length - 1 - i];
        }
        for (int num : rev)
            System.out.println(num + " ");

    }

    // 9. Reverse an array without using another array
    public static void reverseNumberWithoutNewArray() {
        int[] arr = { 28, 63, 54, 77, 12 };
        int start = 0;
        int end = arr.length - 1;
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
        for (int num : arr) {
            System.out.print(num);
            System.out.print(" ");
        }
    }

    // 10. Reverse an array of strings
    public static void reverseStringWithoutNewArray() {
        String[] groceries = { "Bread", "Milk", "Egg", "Coffee", "Cake" };
        int start = 0;
        int end = groceries.length - 1;

        while (start < end) {
            String temp = groceries[start];
            groceries[start] = groceries[end];
            groceries[end] = temp;
            start++;
            end--;
        }
        for (String result : groceries) {
            System.out.print(result);
            System.out.print(" ");
            ;
        }
    }

    // 11. Sort array in ascending order (without built-in methods)
    public static void ascSortWithoutBuiltInMethod() {
        int[] arr = { 12, 43, 11, 29, 80, 45 };
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] > arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        System.out.println("Array in ascending order: ");
        for (int num : arr) {
            System.out.println(num + " ");
        }
    }

    // 12. Sort array in descending order
    public static void descSortWithoutBuiltInMethod() {
        int[] arr = { 12, 43, 11, 29, 80, 45 };
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] < arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        System.out.println("Array in descending order: ");
        for (int num : arr) {
            System.out.println(num + " ");
        }
    }

    // 13. Sort array using Arrays.sort()
    public static void sortWithBuiltInMethod() {
        int[] arr = { 12, 43, 11, 29, 80, 45 };
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));
    }

    // 14. Find second-largest element
    public static void secondLargetElementInArray() {
        int[] arr = { 12, 43, 11, 29, 80, 45 };
        int max = Integer.MIN_VALUE;
        int secondmax = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                secondmax = max;
                max = arr[i];
            } else if (arr[i] > secondmax && arr[i] != max) {
                secondmax = arr[i];
            }
        }
        System.out.println(secondmax);
    }

    // 15. Find second-smallest element
    public static void secondSmallestElementInArray() {
        int[] arr = { 12, 43, 11, 29, 80, 45 };
        int min = Integer.MAX_VALUE;
        int secondmin = Integer.MAX_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < min) {
                secondmin = min;
                min = arr[i];
            } else if (arr[i] < secondmin && arr[i] != min) {
                secondmin = arr[i];
            }
        }
        System.out.println(secondmin);
    }

    // 16. Find duplicate elements
    public static void duplicatesInArray() {
        int[] arr = { 12, 31, 66, 12, 88, 65 };
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                    System.out.println("Duplicate element is " + arr[i] + " and count is " + count);
                    break;
                }
            }

        }

    }

    /*
     * Count frequency of each element
     * Find unique elements
     * Find the first repeating element
     * Remove duplicate elements
     */

}