package org.example;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicates {

    // generic method to remove duplicates
    public static <T> ArrayList<T> removeDuplicates(ArrayList<T> list) {
        Set<T> unique = new LinkedHashSet<>(); // to have them in order
        unique.addAll(list);
        return new ArrayList<>(unique);
    }
}
