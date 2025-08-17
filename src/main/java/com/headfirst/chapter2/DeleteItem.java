package com.headfirst.chapter2;


import java.util.ArrayList;
import java.util.List;

public class DeleteItem {
    public static void main(String[] args) {
        List<Fruit> fruits = new ArrayList<>(List.of(
                new Fruit("(1) banana"),
                new Fruit("(2) apple"),
                new Fruit("(2) apple"),
                new Fruit("(2) apple"),
                new Fruit("(2) apple"),
                new Fruit("(2) apple"),
                new Fruit("(3) orange"),
                new Fruit("(4) grape"),
                new Fruit("(5) pear"),
                new Fruit("(6) peach"),
                new Fruit("(7) plum"),
                new Fruit("(8) kiwi"),
                new Fruit("(9) mango"),
                new Fruit("(10) pineapple"),
                new Fruit("(11) cherry"),
                new Fruit("(12) strawberry"),
                new Fruit("(13) blueberry"),
                new Fruit("(14) raspberry"),
                new Fruit("(15) watermelon"),
                new Fruit("(16) cantaloupe"),
                new Fruit("(17) coconut"),
                new Fruit("(18) apricot"),
                new Fruit("(19) fig"),
                new Fruit("(20) pomegranate"),
                new Fruit("(21) lemon")));

        for (int i = fruits.size() - 1; i >= 0; i--) {
            if ("(2) apple".equals(fruits.get(i).getName())) {
                fruits.remove(i);
            }
        }
        System.out.println("abc");

        // fruits.removeIf(fruit -> "(2) apple".equals(fruit.getName()));
        fruits.forEach(fruit -> System.out.println(fruit.toString()));

    }
}
