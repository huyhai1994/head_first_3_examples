package com.headfirst.chapter8;

// Hippo.java
public class Hippo extends Animal {
    public Hippo(String picture, String food, int hunger, String boundaries, String location) {
        super(picture, food, hunger, boundaries, location);
    }

    @Override
    public void makeNoice() {
        System.out.println("Hippo: Grunt!");
    }

    @Override
    public void eat() {
        System.out.println("Hippo munches on plants.");
    }

}
