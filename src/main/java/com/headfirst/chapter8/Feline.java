package com.headfirst.chapter8;

public abstract class Feline extends Animal {


    public Feline(String picture, String food, int hunger, String boundaries, String location) {
        super(picture, food, hunger, boundaries, location);
    }

    public Feline(){

    }

    @Override
    public void roam() {
        System.out.println("The " + getClass().getSimpleName() + "stalks quietly.");
    }
}
