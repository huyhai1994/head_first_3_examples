package com.headfirst.chapter8;

import java.util.List;

// Cat.java
public class Cat extends Feline {
    private List<String> claws;
    private static int countCat;

    public Cat(String picture, String food, int hunger, String boundaries, String location, List<String> claws) {
        super(picture, food, hunger, boundaries, location);
        this.claws = claws;
        countCat++;
    }

    public Cat() {
        super();
        countCat++;
    }

    public static int getCountCat() {
        return countCat;
    }

    @Override
    public void makeNoice() {
        System.out.println("Cat: Meow.");
    }

    @Override
    public void eat() {
        System.out.println("Cat nibbles its food.");
    }

    public static void main(String[] args) {
        Cat c = new Cat();
        Cat c2 = new Cat();
        Cat c3 = new Cat();
        Cat c4 = new Cat();
        Cat c5 = new Cat();
        Cat c6 = new Cat();
        Cat c7 = new Cat();
        System.out.println(c.hashCode()); // this is a unique ID
        System.out.println(c.toString());
        System.out.println(c.getClass());
        System.out.println(Cat.getCountCat());
    }
}

