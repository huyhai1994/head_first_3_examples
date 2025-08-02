package com.headfirst.chapter2;

public class ATripToObjectVille {
    public static void main(String[] args) {

        Circle circle = new Circle();
        Square square = new Square();
        Triangle triangle = new Triangle();
        Amoeba amoeba = new Amoeba();
        circle.playSound();
        square.playSound();
        triangle.playSound();
        amoeba.playSound();
        circle.rotate();
        square.rotate();
        triangle.rotate();
        amoeba.rotate();
    }
}


