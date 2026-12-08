package com.java;

import java.util.Arrays;

public class Strings {
    public static void main(String[] args) {
        reverseString("CHANDRANI");
        reverseEachCharacterOfWord("Java Programming examples");
        reverseWords("This is reverse word program");
        palindrome("MADAM");
        anagram("CARE", "RACE");
        totalCharacters("SELENIUM TESTING");
        vowelsAndConsonants("Telepathy umbrella");
        upperLowerCase("CHanDRani PauL");
        digitsSpecialchars("Test!@#$%123456789");
        onlyDigit("123CHAN");
        whiteSpace("Java Program Example New");
        caseConversion("CHANDrani pAUL");
        duplicates("JAVAPROGRAMMING");
        maxOccuringCharacter("JAVAPROGRAMMING");
        minOccuringCharacter("JAVAPROGRAMMING");
        nonRepeatChar("JAVAPROGRAMMING");
        repeatChar("JAVAPROGRAMMING");

    }

    // 1. Reverse a string without built-in methods.
    public static void reverseString(String str) {
        String t = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            t = t + str.charAt(i);
        }
        System.out.println("Reverse String: " + t);
    }

    // 2. Palindrome string.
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

    // 3. Anagram strings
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

    // 4. Find duplicate characters.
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

    // 5. Reverse each character of the word in a sentence.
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
        System.out.println("Reverse word in a sentence: This is reverse word program");
        String[] name = str.split(" ");
        for (int i = name.length - 1; i >= 0; i--) {
            System.out.print(name[i]);
            System.out.print(" ");
        }
    }

    // 7. Count the total number of characters
    public static void totalCharacters(String str) {
        int count = 0;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) != ' ') {
                count++;
            }
        }
        System.out.println("Total characters: " + count);
    }

    // 8. Count vowels and consonants
    public static void vowelsAndConsonants(String str) {
        int vowel = 0;
        int consonant = 0;
        str = str.toLowerCase();
        for (int i = 0; i < str.length(); i++) {
            char input = str.charAt(i);
            if (input >= 'a' && input <= 'z') {

                if (input == 'a' || input == 'e' || input == 'i' || input == 'o' || input == 'u') {
                    vowel++;
                } else {
                    consonant++;
                }
            }
        }
        System.out.println("Vowels: " + vowel);
        System.out.println("Consonants: " + consonant);
    }

    // 9. Count uppercase and lowercase letters
    public static void upperLowerCase(String str) {
        int uppercase = 0;
        int lowercase = 0;
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                lowercase++;
            } else if (ch >= 'A' && ch <= 'Z') {
                uppercase++;
            }
        }
        System.out.println("Uppercase count: " + uppercase);
        System.out.println("Lowercase count: " + lowercase);
    }

    // 10. Count digits and special characters
    // (same logic can be used in upper and lowercase)
    public static void digitsSpecialchars(String str) {
        int digit = 0;
        int special = 0;
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (Character.isDigit(ch)) {
                digit++;
            } else if (!Character.isWhitespace(ch) && !Character.isUpperCase(ch) && !Character.isLowerCase(ch)) {
                special++;
            }
        }
        System.out.println("Digits: " + digit);
        System.out.println("Special character: " + special);
    }

    // 11. Remove all whitespaces from a string
    public static void whiteSpace(String str) {
        String result = "";
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch != ' ') {
                result += ch;
            }
        }
        System.out.println("Whitespace removed: " + result);
    }

    // 12. Convert lowercase to uppercase and vice versa
    public static void caseConversion(String str) {
        String result = "";
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                result += (char) (ch - 32);// ASCII diff upper(A-65) and lower(a-97) letters is 32
            } else if (ch >= 'A' && ch <= 'Z') {
                result += (char) (ch + 32);
            } else {
                result += ch;
            }
        }
        System.out.println("Case conversion: " + result);
    }

    // 13. Check whether a string contains only digits
    public static void onlyDigit(String str) {
        boolean isDigit = true;
        for (int i = 0; i < str.length(); i++) {
            char input = str.charAt(i);
            if (!Character.isDigit(input)) {
                isDigit = false;
            }
        }
        if (isDigit)
            System.out.println("string contain digits");
        else
            System.out.println("string doesnt contain only digits");
    }

    // 14. Find the maximum occurring character
    public static void maxOccuringCharacter(String str) {
        char[] input = str.toCharArray();
        int maxCount = 0;
        char maxChar = '\0';
        for (int i = 0; i < input.length; i++) {
            if (input[i] == '\0')
                continue;
            int count = 1;
            for (int j = i + 1; j < input.length; j++) {
                if (input[i] == input[j]) {
                    count++;
                    input[j] = '\0';
                }
            }
            if (count > maxCount) {
                maxCount = count;
                maxChar = input[i];
            }
        }
        System.out.println(maxChar + " = " + maxCount);
    }

    // 15. Find the minimum occurring character
    public static void minOccuringCharacter(String str) {
        char[] ch = str.toCharArray();
        int minCount = Integer.MAX_VALUE;
        char minchar = '\0';
        for (int i = 0; i < ch.length; i++) {
            if (ch[i] == '\0')
                continue;
            int count = 1;
            for (int j = i + 1; j < ch.length; j++) {
                if (ch[i] == ch[j]) {
                    count++;
                    ch[j] = '\0';
                }
            }
            if (count < minCount) {
                minCount = count;
                minchar = ch[i];
            }
        }
        System.out.println(minchar + " = " + minCount);
    }

    // 16. Find the first non-repeated character
    public static void nonRepeatChar(String str) {
        char[] ch = str.toCharArray();
        for (int i = 0; i < ch.length; i++) {
            int count = 0;
            for (int j = 0; j < ch.length; j++) {
                if (ch[i] == ch[j]) {
                    count++;
                }
            }
            if (count == 1) {
                System.out.println("First non-repeated character: " + ch[i]);
                return;
            }
        }

    }

    // 17. Find the first repeated character
    public static void repeatChar(String str) {
        char[] ch = str.toCharArray();
        for (int i = 0; i < ch.length; i++) {
            int count = 0;
            for (int j = 0; j < ch.length; j++) {
                if (ch[i] == ch[j])
                    count++;
            }
            if (count > 1) {
                System.out.println("First repeated character: " + ch[i]);
                return;
            }
        }
    }

    // 18. Find the second repeated character

}
