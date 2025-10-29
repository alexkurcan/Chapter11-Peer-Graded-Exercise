/*
 * Name: Exercise11.java
 * Purpose: Create a Triangle class that extends GeometricObject.
 * Programmer: Alex Kurcan
 * Date: 10/29/2025
 */


// Main class to test the Triangle class
public class Exercise11 {
    public static void main(String[] args) {
        // Create a triangle with sides 1, 1.5, and 1
        Triangle triangle = new Triangle(1, 1.5, 1);

        // Set color and filled status
        triangle.setColor("yellow");
        triangle.setFilled(true);

        // Print triangle info
        System.out.println(triangle);

        // Print area of the triangle
        System.out.println("The area is " + triangle.getArea());

        // Print perimeter of the triangle
        System.out.println("The perimeter is " + triangle.getPerimeter());

        // Print color and filled status
        System.out.println("Color: " + triangle.getColor());
        System.out.println("Filled: " + triangle.isFilled());
    }
}

// Base class for geometric shapes
class GeometricObject {
    private String color = "white"; // default color
    private boolean filled;         // true if shape is filled
    private java.util.Date dateCreated; // when the object was created

    // No-arg constructor sets creation date
    public GeometricObject() {
        dateCreated = new java.util.Date();
    }

    // Constructor with color and filled values
    public GeometricObject(String color, boolean filled) {
        dateCreated = new java.util.Date();
        this.color = color;
        this.filled = filled;
    }

    // Get the color
    public String getColor() {
        return color;
    }

    // Set the color
    public void setColor(String color) {
        this.color = color;
    }

    // Check if filled
    public boolean isFilled() {
        return filled;
    }

    // Set filled status
    public void setFilled(boolean filled) {
        this.filled = filled;
    }

    // Get the creation date
    public java.util.Date getDateCreated() {
        return dateCreated;
    }

    // Return a string with basic info
    public String toString() {
        return "created on " + dateCreated + "\ncolor: " + color + " and filled: " + filled;
    }
}

// Triangle class that extends GeometricObject
class Triangle extends GeometricObject {
    private double side1;
    private double side2;
    private double side3;

    // Default triangle with all sides = 1
    public Triangle() {
        side1 = 1.0;
        side2 = 1.0;
        side3 = 1.0;
    }

    // Constructor that lets you set the sides
    public Triangle(double s1, double s2, double s3) {
        side1 = s1;
        side2 = s2;
        side3 = s3;
    }

    // Return side1
    public double getSide1() {
        return side1;
    }

    // Return side2
    public double getSide2() {
        return side2;
    }

    // Return side3
    public double getSide3() {
        return side3;
    }

    // Find perimeter (add all sides)
    public double getPerimeter() {
        return side1 + side2 + side3;
    }

    // Find area using Heron’s Formula
    public double getArea() {
        double s = getPerimeter() / 2; // half the perimeter
        double area = Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));
        return area;
    }

    // Show simple info about the triangle
    public String toString() {
        return "Triangle sides: " + side1 + ", " + side2 + ", " + side3;
    }
}
