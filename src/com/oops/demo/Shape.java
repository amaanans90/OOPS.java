package com.oops.demo;

// Interface
interface Drawable {
    void draw();
}

// Abstract class
abstract class Shape implements Drawable {
    String color;

    Shape(String color) {
        this.color = color;
    }

    abstract double area();

    void displayColor() {
        System.out.println("Color: " + color);
    }
}