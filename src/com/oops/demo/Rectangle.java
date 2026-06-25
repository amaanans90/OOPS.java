package com.oops.demo;

class Rectangle extends Shape {

    double length, width;

    // Constructor
    Rectangle(String color, double length, double width) {
        super(color);
        this.length = length;
        this.width = width;
    }

    // Method Overriding
    @Override
    double area() {
        return length * width;
    }

    // Method Overloading
    void display() {
        System.out.println("Rectangle | Length: " + length + ", Width: " + width);
    }

    void display(String label) {
        System.out.println(label + " | Rectangle | Length: " + length + ", Width: " + width);
    }

    // Overriding draw() from Drawable interface
    @Override
    public void draw() {
        System.out.println("Drawing a rectangle: " + length + " x " + width);
    }
}