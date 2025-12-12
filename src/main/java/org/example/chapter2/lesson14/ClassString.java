package org.example.chapter2.lesson14;

public class ClassString {
    static void main(String[] args) {
        printMessage("Vlad");
        System.out.println("Rectangle square = " + calcRectangleSquare(5,10));
        System.out.println("Square = " + calcSquare(5));
        System.out.println("Sum of Squares = " + (calcRectangleSquare(5, 10) + calcSquare(5)));

        String str1 = "I like black coffee";
        String str3 = "I like coffee!!!";

        System.out.println(str1.toUpperCase());
        System.out.println(str1.toLowerCase());

        String str2 = "I like coffee";
        String str4 = new String("I like coffee");
        String substring = str3.substring(0,13);
        System.out.println("Substring = " + substring);
//        boolean b = str2 == str4;
//        boolean b2 = str2.equals(substring);
//        System.out.println(b);
//        System.out.println(b2);

        boolean like = str1.startsWith(" like",1);
        boolean like2 = str1.endsWith("fee!");
        System.out.println(like);

        System.out.println(str1.replace("black", "white"));

        System.out.println(str3.indexOf("!!!"));
        System.out.println(str3.indexOf("abc"));



    }

    private static void printMessage(String name) {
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
