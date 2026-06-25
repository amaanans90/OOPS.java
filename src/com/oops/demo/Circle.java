package com.oops.demo;

class Circle extends Shape {

    double radius;

    // Constructor
    Circle(String color, double radius) {
        super(color);
        this.radius = radius;
    }

    // Method Overriding
    @Override
    double area() {
        return Math.PI * radius * radius;
    }

    // Method Overloading
    void display() {
        System.out.println("Circle | Radius: " + radius);
    }

    void display(String label) {
        System.out.println(label + " | Circle | Radius: " + radius);
    }

    // Overriding draw() from Drawable interface
    @Override
    public void draw() {
        System.out.println("Drawing a circle with radius: " + radius);
    }
}