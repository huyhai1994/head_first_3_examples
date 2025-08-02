package com.headfirst.chapter8;

// Canine.java
public abstract class Canine extends Animal {
    public Canine(String picture, String food, int hunger, String boundaries, String location) {
        super(picture, food, hunger, boundaries, location);
    }

    public Canine(){

    }

    // all canines share a similar roaming style
    @Override
    public void roam() {
        System.out.println("The " + getClass().getSimpleName() + " runs in a pack.");
    }
}
