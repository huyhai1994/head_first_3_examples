package com.headfirst.chapter1;

import java.util.Scanner;

public class SimpleIfDemo {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("Enter an integer...");
        int number = input.nextInt();
        System.out.println("Enter an double...");
        double numberDouble = input.nextDouble();
        if (number == 0) {
            System.out.println("enter 0...");
        }
        System.out.println(numberDouble);

        var ramdomIntNumber =  (Math.random()*100);
        System.out.println(ramdomIntNumber);
    }
}
