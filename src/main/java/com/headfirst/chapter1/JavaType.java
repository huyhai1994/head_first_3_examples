package com.headfirst.chapter1;

public class JavaType {
    public static void main(String[] args) {
        try {
            int[] array = new int[3];
            array[4] = 1;
            System.out.println("this code wont work");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("System failed...");
            e.getStackTrace();
        }
    }
}