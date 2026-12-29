package com.java.Collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;

// ArrayList, LinkedList, Vector
public class ArrayListExample {
    public static void main(String[] args) {
        // listExample();
        // aLAddElements();
        // aLUsingLoop();
        // aLAddUdateSpecificIndex();
        // aLRemoveByIndexValue();
        // aLLargetSmallestElement();
        // aLReverse();
        // aLSecondLargest();
        // aLSecondSmallest();
        // aLDuplicate();
        // aLRemoveDuplicate();
        // aLRepeating();
        // aLNonRepeat();
        // aLEvenOdd();
        // aLSumAvg();

    }

    public static void listExample() {
        ArrayList<String> a = new ArrayList<String>();
        a.add("java");
        a.add("data");
        a.add("test");
        a.set(0, "selenium");// used to replace value
        System.out.println(a);
        System.out.println(a.contains("data"));
        System.out.println(a.indexOf("test"));
        System.out.println(a.size());
        System.out.println(a.isEmpty());
        // important - sequence is maintained, allows duplicates
        ListIterator<String> i = a.listIterator();
        while (i.hasNext()) {
            System.out.println(i.next());
        }
    }

    // 1. Create an ArrayList and add elements
    public static void aLAddElements() {
        ArrayList<Integer> ar = new ArrayList<>();
        ar.add(10);
        ar.add(20);
        ar.add(30);
        ar.add(40);
        ar.add(50);
        System.out.print(ar);
    }

    // 2. Print elements using different loops
    public static void aLUsingLoop() {
        ArrayList<Integer> ar = new ArrayList<>();
        ar.add(10);
        ar.add(20);
        ar.add(30);
        ar.add(40);
        ar.add(50);
        for (int i = 0; i < ar.size(); i++) {
            System.out.print(ar.get(i));
            System.out.print(" ");
        }
    }

    // 3. Add and update elements at a specific index
    public static void aLAddUdateSpecificIndex() {
        ArrayList<Integer> ar = new ArrayList<>();
        ar.add(10);
        ar.add(20);
        ar.add(30);
        ar.set(0, 40);
        ar.add(1, 80);
        System.out.print(ar);
    }

    // 4. Remove elements by index and value
    public static void aLRemoveByIndexValue() {
        ArrayList<Integer> ar = new ArrayList<>();
        ar.add(10);
        ar.add(20);
        ar.add(30);
        ar.add(40);
        ar.add(50);
        ar.remove(0); // index
        ar.remove(Integer.valueOf(20)); // value
        System.out.print(ar);
    }

    // 5. Find the largest and smallest elements
    public static void aLLargetSmallestElement() {
        List<Integer> ar = new ArrayList<>(Arrays.asList(10, 20, 40, 60));
        int max = ar.get(0);
        int min = ar.get(0);
        for (int i = 0; i < ar.size(); i++) {
            if (ar.get(i) > max) {
                max = ar.get(i);
            }

            if (ar.get(i) < min) {
                min = ar.get(i);
            }
        }
        System.out.println("Largest element: " + max);
        System.out.println("Smallest element: " + min);
        // System.out.println(ar.stream().mapToInt(e -> e).max().getAsInt());
        // System.out.println(ar.stream().mapToInt(e -> e).min().getAsInt());
        // System.out.println("Largest" + ar.stream().sorted((ele1, ele2) ->
        // ele2.compareTo(ele1)).findFirst().get());
        // System.out.println("Smallest" + ar.stream().sorted((ele1, ele2) ->
        // ele1.compareTo(ele2)).findFirst().get());
    }

    // 6. Reverse an ArrayList without Collections.reverse()
    public static void aLReverse() {
        List<Integer> ar = new ArrayList<>(Arrays.asList(10, 20, 40, 60));
        System.out.println("Reverse of list: ");
        for (int num : ar) {

            System.out.println(num);
        }
        // ar.forEach(reverse -> System.out.println(reverse));

    }

    // 7. Find the second-largest element
    public static void aLSecondLargest() {
        List<Integer> ar = new ArrayList<>(Arrays.asList(10, 40, 20, 50, 30));
        int max = ar.get(0);
        int secondMax = Integer.MIN_VALUE;
        for (int i = 0; i < ar.size(); i++) {
            int num = ar.get(i);
            if (num > max) {
                secondMax = max;
                max = num;
            } else if (num > secondMax && num != max) {
                secondMax = max;
            }
        }
        if (secondMax == Integer.MIN_VALUE) {
            System.out.println("No match");
        } else {
            System.out.println("Second largest element is: " + secondMax);
        }
        // System.out.println(ar.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().get());
    }

    // 8. Find the second-smallest element
    public static void aLSecondSmallest() {
        List<Integer> ar = new ArrayList<>(Arrays.asList(10, 40, 20, 50, 30));
        int min = ar.get(0);
        int secondMin = Integer.MAX_VALUE;
        for (int num : ar) {
            if (num < min) {
                secondMin = min;
                min = num;
            } else if (num < secondMin && num != min) {
                secondMin = num;
            }
        }
        if (secondMin == Integer.MAX_VALUE) {
            System.out.println("No match");
        } else {
            System.out.println("Second smallest element is: " + secondMin);
        }
        // System.out.println(ar.stream().sorted((e1, e2) ->
        // e1.compareTo(e2)).skip(1).findFirst().get());
    }

    // 9. Find duplicate elements
    public static void aLDuplicate() {
        List<Integer> ar = new ArrayList<>(Arrays.asList(10, 20, 30, 20, 40, 10, 50));
        for (int i = 0; i < ar.size(); i++) {
            int num1 = ar.get(i);
            for (int j = i + 1; j < ar.size(); j++) {
                int num2 = ar.get(j);
                if (num1 == num2) {
                    System.out.println("Duplicate: " + num1);
                }
            }
        }
    }

    // 10. Remove duplicate elements
    public static void aLRemoveDuplicate() {
        List<Integer> ar = new ArrayList<>(Arrays.asList(10, 20, 30, 20, 40, 10));
        System.out.println("Before: " + ar);
        for (int i = 0; i < ar.size(); i++) {
            int num1 = ar.get(i);
            for (int j = i + 1; j < ar.size(); j++) {
                int num2 = ar.get(j);
                if (num1 == num2) {
                    ar.remove(j);
                    j--;
                }
            }
        }
        System.out.println("After: " + ar);
    }

    // 11. Find the first repeating element
    public static void aLRepeating() {
        List<Integer> ar = new ArrayList<>(Arrays.asList(10, 20, 30, 20, 40, 10));

        for (int i = 0; i < ar.size(); i++) {
            int count = 0;
            for (int j = 0; j < ar.size(); j++) {
                if (ar.get(i).equals(ar.get(j))) {
                    count++;
                }
            }
            if (count > 1) {
                System.out.println(ar.get(i));
                break;
            }
        }
    }

    // 12. Find the first non-repeating element
    public static void aLNonRepeat() {
        List<Integer> ar = new ArrayList<>(Arrays.asList(10, 20, 30, 20, 10, 40));
        for (int i = 0; i < ar.size(); i++) {
            int count = 0;
            for (int j = 0; j < ar.size(); j++) {
                if (ar.get(i).equals(ar.get(j))) {
                    count++;
                }
            }
            if (count == 1) {
                System.out.println(ar.get(i));
                break;
            }
        }

    }

    // 13. Count even and odd numbers
    public static void aLEvenOdd() {
        List<Integer> ar = new ArrayList<>(Arrays.asList(10, 15, 20, 25, 30, 35, 37));
        int even = 0;
        int odd = 0;
        for (int num : ar) {
            if (num % 2 == 0) {
                even++;
            } else
                odd++;
        }
        System.out.println("Odd: " + odd + " && " + "Even: " + even);
        // System.out.println(ar.stream().filter(e -> e % 2 == 0).count());
        // System.out.println(ar.stream().filter(e -> e % 2 != 0).count());
    }

    // 14. Find the sum and average of elements
    public static void aLSumAvg() {
        List<Integer> ar = new ArrayList<>(Arrays.asList(10, 20, 30, 40, 50));
        int sum = 0;
        double avg = 0;
        for (int num : ar)
            sum += num;
        avg = sum / ar.size();
        System.out.println("Sum: " + sum);
        System.out.println("Average: " + avg);
        // System.out.println(ar.stream().mapToInt(e -> e).sum());
        // System.out.println(ar.stream().mapToInt(e -> e).average().getAsDouble());
    }

}
