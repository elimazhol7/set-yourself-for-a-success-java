package org.example;
import java.util.ArrayList;

public class App {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(1);
        list.add(3);
        list.add(3);
        list.add(5);

        System.out.println("Original list: " + list);
        System.out.println("Without duplicates: " + RemoveDuplicates.removeDuplicates(list));
    }
}
