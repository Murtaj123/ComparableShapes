COMPARABLE SHAPES

Java Micro-Project Report

1. Introduction

Comparable Shapes is a Java application that demonstrates how different geometric shapes can be compared and sorted based on their areas.

The project uses Java interfaces and the Comparable interface to arrange objects in ascending order of area.

2. Problem Statement

To develop a Java program in which different geometric shapes implement a comparison interface. The program must compare shapes using their area and sort an array of mixed shapes from smallest to largest.

3. Objectives

- To understand interfaces in Java.
- To implement the Comparable interface.
- To calculate the area of different geometric shapes.
- To compare objects using the "compareTo()" method.
- To sort mixed objects using "Arrays.sort()".

4. Software Requirements

- Programming Language: Java
- JDK Version: 27
- IDE: Visual Studio Code
- Operating System: Windows

5. Concepts Used

Interface: An interface defines methods that implementing classes must provide.

Comparable Interface: It allows objects to be compared with each other.

compareTo(): This method compares two shapes based on their areas.

Method Overriding: Each shape class provides its own implementation of the area calculation.

Arrays.sort(): It sorts the shape objects in ascending order.

6. Class Design

The project contains the following components:

1. ComparableShape: Defines area(), getName(), and compareTo().
2. Circle: Calculates the area of a circle.
3. Rectangle: Calculates the area of a rectangle.
4. Triangle: Calculates the area of a triangle.
5. Main: Creates shape objects, displays them, and sorts them.

7. Working of the Project

1. Create different shape objects.
2. Calculate the area of each shape.
3. Store all objects in a ComparableShape array.
4. Display the shapes before sorting.
5. Use Arrays.sort() to sort the shapes.
6. Display the sorted shapes from smallest to largest.

8. Sample Output

Before Sorting:

Circle : 78.54
Rectangle : 50.00
Triangle : 24.00
Circle : 28.27
Rectangle : 12.00

After Sorting (Smallest to Largest):

Rectangle : 12.00
Triangle : 24.00
Circle : 28.27
Rectangle : 50.00
Circle : 78.54

9. Advantages

- Demonstrates code reusability.
- Makes object comparison simple.
- Supports sorting different types of shapes together.
- Demonstrates practical use of Java interfaces.

10. Conclusion

The Comparable Shapes project successfully demonstrates the use of Java interfaces, the Comparable interface, method overriding, and sorting.

The program calculates the areas of different geometric shapes and sorts them in ascending order. This project improves understanding of object-oriented programming concepts in Java.

11. Complete Java Source Code

import java.util.Arrays;

// Interface for comparing different shapes based on area
interface ComparableShape extends Comparable<ComparableShape> {

    // Method to calculate area
    double area();

    // Method to return shape name
    String getName();

    // Compare two shapes based on their areas
    @Override
    default int compareTo(ComparableShape other) {
        return Double.compare(this.area(), other.area());
    }
}

// Circle class
class Circle implements ComparableShape {

    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public String getName() {
        return "Circle";
    }
}

// Rectangle class
class Rectangle implements ComparableShape {

    double length, breadth;

    Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    @Override
    public double area() {
        return length * breadth;
    }

    @Override
    public String getName() {
        return "Rectangle";
    }
}

// Triangle class
class Triangle implements ComparableShape {

    double base, height;

    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    public double area() {
        return 0.5 * base * height;
    }

    @Override
    public String getName() {
        return "Triangle";
    }
}

// Main class
public class Main {

    public static void main(String[] args) {

        // Create an array of different shapes
        ComparableShape[] shapes = {
            new Circle(5),
            new Rectangle(10, 5),
            new Triangle(8, 6),
            new Circle(3),
            new Rectangle(4, 3)
        };

        // Display shapes before sorting
        System.out.println("Before Sorting:");

        for (ComparableShape shape : shapes) {
            System.out.printf("%s : %.2f%n",
                    shape.getName(), shape.area());
        }

        // Sort shapes based on area
        Arrays.sort(shapes);

        // Display shapes after sorting
        System.out.println("\nAfter Sorting (Smallest to Largest):");

        for (ComparableShape shape : shapes) {
            System.out.printf("%s : %.2f%n",
                    shape.getName(), shape.area());
        }
    }
}

12. Final Result

The program successfully compares different geometric shapes based on their areas and sorts them in ascending order using the Java Comparable interface.

The project demonstrates the practical application of interfaces, method overriding, object comparison, and sorting in Java.