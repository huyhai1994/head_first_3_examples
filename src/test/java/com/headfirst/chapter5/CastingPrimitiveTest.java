package com.headfirst.chapter5;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CastingPrimitiveTest {
    @Test
    @DisplayName("Lost Data when casting from big primitive data to smaller one!")
    void testCastingFloat() {
        float f = 3.14F;
        int x = (int) f;
        assertEquals(3, x);
    }
}
