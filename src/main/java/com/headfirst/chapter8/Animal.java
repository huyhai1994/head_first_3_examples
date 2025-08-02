package com.headfirst.chapter8;

public abstract class  Animal {
    private String picture;
    private String food;
    private int hunger;
    private String boundaries;
    private String location;

    public Animal(String picture, String food, int hunger, String boundaries, String location) {
        this.picture = picture;
        this.food = food;
        this.hunger = hunger;
        this.boundaries = boundaries;
        this.location = location;
    }

    public Animal() {
    }

    public abstract void makeNoice();

    public abstract void eat();

    public void sleep() {
        System.out.println(getClass().getSimpleName() + " sleeps zzz…");
    }

    public void roam() {
        System.out.println(getClass().getSimpleName() + " roams around its territory.");
    }
}
