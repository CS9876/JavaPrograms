package com.java.Collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

// HashSet, LinkedHashSet, TreeSet
public class HashSetExample {
    public static void main(String[] args) {
        setExample();
        hSAddElements();
        hSAddDuplicate();
        hSElementExist();
        hSRemove();
        hSIterate();
        hSIterateForEach();
        hSRemoveDuplicateInteger();
        hSDuplicateInArray();
    }

    public static void setExample() {
        HashSet<String> hs = new HashSet<String>();
        hs.add("test");
        hs.add("rest");
        hs.add("fest");
        System.out.println(hs.size());
        System.out.println(hs.isEmpty());
        System.out.println(hs.contains("test"));
        System.out.println(hs.remove("fest"));
        System.out.println(hs);
        // important - sequence is not maintained, doesn't allows duplicate
        Iterator<String> i = hs.iterator();
        while (i.hasNext()) {
            System.out.println(i.next());
        }
    }

    // 1. Create a HashSet and add 5 elements.
    public static void hSAddElements() {
        HashSet<Integer> hs = new HashSet<>();
        hs.add(20);
        hs.add(40);
        hs.add(10);
        hs.add(30);
        hs.add(90);
        System.out.println(hs);
    }

    // 2. Add duplicate elements and observe the output.
    public static void hSAddDuplicate() {
        HashSet<Integer> hs = new HashSet<>();
        hs.add(20);
        hs.add(40);
        hs.add(90);
        hs.add(20);
        hs.add(90);
        System.out.println(hs);
    }

    // 3. Check whether an element exists using contains().
    public static void hSElementExist() {
        HashSet<Integer> hs = new HashSet<>(Arrays.asList(30, 50, 10, 80, 20));
        System.out.println("Check if element exist: ");
        System.out.println(hs.contains(80));

    }

    // 4. Remove an element from HashSet
    public static void hSRemove() {
        HashSet<Integer> hs = new HashSet<>(Arrays.asList(30, 50, 10, 80, 20));
        hs.remove(10);
        System.out.println(hs);

    }

    // 5. Iterate HashSet using Iterator
    public static void hSIterate() {
        HashSet<Integer> hs = new HashSet<>(Arrays.asList(30, 50, 10, 80, 20));
        System.out.println("Iterate HashSet using Iterator:");
        Iterator<Integer> i = hs.iterator();
        while (i.hasNext()) {
            System.out.println(i.next());
        }
    }

    // 6. Iterate HashSet using for-each
    public static void hSIterateForEach() {
        HashSet<Integer> hs = new HashSet<>(Arrays.asList(30, 50, 10, 80, 20));
        System.out.println("Iterate HashSet using for-each:");
        for (int num : hs) {
            System.out.println(num);
        }
    }

    // 7. Remove duplicate elements from an ArrayList using HashSet
    public static void hSRemoveDuplicateInteger() {
        List<Integer> ar = new ArrayList<>(Arrays.asList(30, 50, 10, 50, 30));
        HashSet<Integer> hs = new HashSet<>(ar);
        System.out.println("Remove duplicate characters from Integer" + hs);
    }

    // 8. Find duplicate elements in an array using HashSet
    public static void hSDuplicateInArray() {
        int[] arr = { 10, 20, 30, 40, 20, 50, 10, 60, 30 };
        System.out.println("Duplicate elements in an array using HashSet:");
        HashSet<Integer> present = new HashSet<>();
        HashSet<Integer> dup = new HashSet<>();
        for (int num : arr) {
            if (!present.add(num)) {
                dup.add(num);
            }
        }
        System.out.println(present);
    }

    // Remove duplicate characters from String
    // Remove duplicate words from sentence
    // Find duplicate characters in String
    // Find union of two HashSets
    // Find intersection of two HashSets
    // Find difference between two HashSets
    // Find second-largest unique number
    // Find smallest unique number
}
