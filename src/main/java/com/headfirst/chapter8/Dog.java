package com.headfirst.chapter8;

import java.util.ArrayList;

// Dog.java
public class Dog extends Canine {
    public Dog(String picture, String food, int hunger, String boundaries, String location) {
        super(picture, food, hunger, boundaries, location);
    }

    public Dog() {
        super();
    }

    @Override
    public void makeNoice() {

    }

    @Override
    public void eat() {

    }


    @Override
    public String toString() {
        return "this is my dogg!!!!";
    }


    public static void main(String[] args) {
/*
        ArrayList<Dog> myDogArrayList = new ArrayList<>();
        Dog aDog = new Dog();
        myDogArrayList.add(aDog);
        Dog d = myDogArrayList.get(0);
        System.out.println(d.toString());
*/

        ArrayList<Object> myDogArrayList = new ArrayList<>();
        Dog aDog = new Dog();
        myDogArrayList.add(aDog);
        if (aDog instanceof Dog) {
            Dog d = (Dog) myDogArrayList.get(0);
            System.out.println(d.toString());
        }

    }

}
