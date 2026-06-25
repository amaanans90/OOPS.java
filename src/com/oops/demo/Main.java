package com.oops.demo;

public class Main {
    public static void main(String[] args) {

        System.out.println("===== Class & Object =====");
        Circle c1 = new Circle("Red", 5.0);
        Rectangle r1 = new Rectangle("Blue", 4.0, 6.0);

        System.out.println("===== Constructor =====");
        System.out.println("Circle color: " + c1.color);
        System.out.println("Rectangle color: " + r1.color);

        System.out.println("\n===== Method Overloading =====");
        c1.display();
        c1.display("Shape 1");
        r1.display();
        r1.display("Shape 2");

        System.out.println("\n===== Method Overriding =====");
        System.out.println("Circle area: " + c1.area());
        System.out.println("Rectangle area: " + r1.area());

        System.out.println("\n===== Inheritance =====");
        c1.displayColor();
        r1.displayColor();

        System.out.println("\n===== Interface =====");
        c1.draw();
        r1.draw();

        System.out.println("\n===== Abstract Class =====");
        Shape s = new Circle("Green", 3.0);
        System.out.println("Abstract ref area: " + s.area());
        s.draw();
    }
}