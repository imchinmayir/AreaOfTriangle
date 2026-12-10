
package com.example.areaoftriangle;

public class AreaOfTriangle {

    public double calculateArea(double base, double height) {
        return 0.5 * base * height;
    }

    public static void main(String[] args) {
        AreaOfTriangle triangle = new AreaOfTriangle();

        double area = triangle.calculateArea(10, 5);

        System.out.println("Area of Triangle: " + area);
    }
}

