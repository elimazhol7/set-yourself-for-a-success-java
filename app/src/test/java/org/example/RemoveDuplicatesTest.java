package org.example;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class RemoveDuplicatesTest {

    @Test
    public void testEmptyList() {
        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<Integer> result = RemoveDuplicates.removeDuplicates(list);

        assertTrue(result.isEmpty());
    }

    @Test
    public void testSingleElement() {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);

        ArrayList<Integer> result = RemoveDuplicates.removeDuplicates(list);

        assertEquals(1, result.size());
        assertEquals(1, result.get(0));
    }

    @Test
    public void testNoDuplicates() {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);

        ArrayList<Integer> result = RemoveDuplicates.removeDuplicates(list);

        assertEquals(list, result); // order preserved
    }

    @Test
    public void testStringDuplicates() {
        ArrayList<String> list = new ArrayList<>();
        list.add("A");
        list.add("A");
        list.add("B");

        ArrayList<String> expected = new ArrayList<>();
        expected.add("A");
        expected.add("B");

        ArrayList<String> result = RemoveDuplicates.removeDuplicates(list);

        assertEquals(expected, result);
    }

    @Test
    public void testMultipleDuplicates() {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(1);
        list.add(3);
        list.add(3);
        list.add(5);
        list.add(5);

        ArrayList<Integer> expected = new ArrayList<>();
        expected.add(1);
        expected.add(3);
        expected.add(5);

        ArrayList<Integer> result = RemoveDuplicates.removeDuplicates(list);

        assertEquals(expected, result);
    }
}
