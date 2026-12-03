package com.java;

import java.util.ArrayList;

public class Collections {
    public static void main(String[] args) {
        ArrayList();
    }

    // Maintains order
    public static void ArrayList() {
        ArrayList<String> Grocery = new ArrayList<String>();
        Grocery.add("Bread");
        Grocery.add("Milk");
        Grocery.add("Eggs");
        Grocery.add("Tofu");
        System.out.println(Grocery);
        System.out.println(Grocery.get(1));
        System.out.println(Grocery.set(3, "Oranges"));
        Grocery.size();
        System.out.println(Grocery);
    }
}
