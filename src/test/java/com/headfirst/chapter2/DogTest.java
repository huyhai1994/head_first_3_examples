package com.headfirst.chapter2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DogTest {
    private Dog dog;

    @BeforeEach
    void setUpDog() {
        dog = new Dog();
    }

    @Test
    @DisplayName("test the bark instance method...")
    void DogBarkTest() {
        String bark = dog.bark();
        assertEquals("Gâu Gâu", bark);
    }

    @Test
    @DisplayName("test size...")
    void DogSizeTest() {
        dog.setSize(50);
        assertEquals(50, dog.getSize());
    }
}