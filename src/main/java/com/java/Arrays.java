package com.java;

public class Arrays {
    public static void main(String[] args) {
        printAllArray();
        sumOfArray();
        averageOfArray();
        largestElementOfArray();
        smallestElementOfArray();
        evenOddNumbersInArray();
        linearSearch();
        reverseNumberWithNewArray();
        reverseNumberWithoutNewArray();
        reverseStringWithoutNewArray();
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

    // 11. Reverse an array of strings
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

}