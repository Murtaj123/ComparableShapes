package src;
import java.util.Arrays;
interface ComparableShape extends Comparable<ComparableShape> {

    double area();

    String getName();

    @Override
    default int compareTo(ComparableShape other) {
        return Double.compare(this.area(), other.area());
    }
}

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

class Rectangle implements ComparableShape {

    double length;
    double breadth;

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

class Triangle implements ComparableShape {

    double base;
    double height;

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

public class Main {

    public static void main(String[] args) {

        ComparableShape[] shapes = {
            new Circle(5),
            new Rectangle(10, 5),
            new Triangle(8, 6),
            new Circle(3),
            new Rectangle(4, 3)
        };

        System.out.println("Before Sorting:");

        for (ComparableShape shape : shapes) {
            System.out.printf("%s : %.2f%n",
                    shape.getName(), shape.area());
        }

        Arrays.sort(shapes);

        System.out.println("\nAfter Sorting (Smallest to Largest):");

        for (ComparableShape shape : shapes) {
            System.out.printf("%s : %.2f%n",
                    shape.getName(), shape.area());
        }
    }
}