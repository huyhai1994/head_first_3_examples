package com.headfirst;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class StringTest {

    private static String string1;
    private static String string2;

    @BeforeEach
    void setUp() {
        string1 = "Java";
        string2 = "JAVA";
    }

    @Test
    @DisplayName("Don't use == operator to compare value of two string")
    void testStringPool() {
        assertFalse(string1 == string2);
    }

    @Test
    @DisplayName("use equals() or equalsIgnoreCase() instead")
    void testStringEqualsMethod() {
        assertTrue(string1.equals(string2));
        assertTrue(string1.equalsIgnoreCase(string2));
    }

    @Test
    @DisplayName("loop through String object")
    void loopStringObject() {
        try {
            // using enhanced for loop
            for (char c : string1.toCharArray()) {
                System.out.println(c);
            }
            // using foreach loop
            string1.chars().forEach(c -> {
                System.out.println((char) c);
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
