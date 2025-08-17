package com.headfirst.chapter2;

public class Dog {
    private int size;
    private String breed;
    private String name;

    String bark() {
        return "Gâu Gâu";
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
