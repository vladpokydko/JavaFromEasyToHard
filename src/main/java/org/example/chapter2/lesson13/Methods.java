package org.example.chapter2.lesson13;

public class Methods {
    static void main(String[] args) {
        printMessage("Vlad");
        calcRectangleSquare(5, 10);
        int a = 6;
        int b = 10;
        int rectangleSquare = calcRectangleSquare(a, b);
        System.out.println("Rectangle square = " + rectangleSquare);
        int square = calcSquare(b);
        System.out.println("Square = " + square);

        int sumOfSquares = rectangleSquare + square;
        System.out.println("sumOfSquares = " + sumOfSquares);
        System.out.println("Sum Of Squares = " + (rectangleSquare + square));
        System.out.println("Sum of Squares = " + (calcRectangleSquare(a, b) + calcSquare(b)));

    }

    static void printMessage(String name) {
        System.out.println("Hello " + name + "!!!");
    }

    static int calcRectangleSquare(int x, int y) {
        int square = x * y;
        return square;
    }

    static int calcSquare(int x) {
        return x * x;
    }

}
