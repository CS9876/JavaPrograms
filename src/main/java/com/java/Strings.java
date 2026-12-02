package com.java;

import java.util.Arrays;

public class Strings {
    public static void main(String[] args) {
        // reverseString("CHANDRANI");
        // palindrome("MADAM");
        // anagram("CARE", "RACE");
        // duplicates("JavaProgramming");
        // reverseEachCharacterOfWord("Java Programming examples");
        reverseWords("This is reverse word program");
    }

    // 1 Reverse a string without built-in methods.
    public static void reverseString(String str) {
        String t = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            t = t + str.charAt(i);
        }
        System.out.println("Reverse String: " + t);
    }

    // 2 Palindrome string.
    public static void palindrome(String str) {
        String t = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            t = t + str.charAt(i);
        }
        if (str.equals(t)) {
            System.out.println("Palindrome: TRUE");
        } else {
            System.out.println("Palindrome: FALSE");
        }
    }

    // 3 Anagram strings
    public static void anagram(String str1, String str2) {
        char[] a = str1.toCharArray();
        char[] b = str2.toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        if (Arrays.equals(a, b)) {
            System.out.println("Anagram: TRUE");
        } else {
            System.out.println("Anagram: FALSE");
        }
    }

    // 4 Find duplicate characters.
    public static void duplicates(String str) {
        char[] c = str.toCharArray();
        System.out.println("Duplicates in the given string: JavaProgramming");
        for (int i = 0; i < c.length; i++) {
            if (c[i] == '\0')
                continue;
            int count = 1;
            for (int j = i + 1; j < c.length; j++) {
                if (c[i] == c[j]) {
                    count++;
                    c[j] = '\0';
                }
            }
            if (count > 1) {
                System.out.println(c[i] + " = " + count);
            }
        }
    }

    // 5 Reverse each character of the word in a sentence.
    public static void reverseEachCharacterOfWord(String str) {
        System.out.println("Reverse each character of word: Java Programming example");
        String[] names = str.split(" ");
        for (int i = 0; i < names.length; i++) {
            String input = names[i];
            for (int j = input.length() - 1; j >= 0; j--) {
                System.out.print(input.charAt(j));
            }
            System.out.print(" ");
        }
    }

    // 6. Reverse words in a sentence
    public static void reverseWords(String str) {
        String[] name = str.split(" ");
        for (int i = name.length - 1; i >= 0; i--) {
            System.out.print(name[i]);
            System.out.print(" ");
        }

    }

}
