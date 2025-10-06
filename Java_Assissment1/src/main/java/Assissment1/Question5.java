package Assissment1;


    // Abstract class Shape
    abstract class Shape {
        // Abstract methods
        abstract double area();
        abstract double perimeter();
    }

    // Circle class extending Shape
    class Circle extends Shape {
        private double radius;

        public Circle(double radius) {
            this.radius = radius;
        }

        @Override
        double area() {
            return Math.PI * radius * radius;
        }

        @Override
        double perimeter() {
            return 2 * Math.PI * radius;
        }
    }

    // Rectangle class extending Shape
    class Rectangle extends Shape {
        private double length;
        private double width;

        public Rectangle(double length, double width) {
            this.length = length;
            this.width = width;
        }

        @Override
        double area() {
            return length * width;
        }

        @Override
        double perimeter() {
            return 2 * (length + width);
        }
    }

    // Test class
    public class Question5 {
        public static void main(String[] args) {
            Shape circle = new Circle(5); // radius = 5
            Shape rectangle = new Rectangle(4, 6); // length=4, width=6

            System.out.println("Circle Area: " + circle.area());
            System.out.println("Circle Perimeter: " + circle.perimeter());

            System.out.println("Rectangle Area: " + rectangle.area());
            System.out.println("Rectangle Perimeter: " + rectangle.perimeter());
        }
    }


