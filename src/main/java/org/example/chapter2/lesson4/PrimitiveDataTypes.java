package org.example.chapter2.lesson4;

public class PrimitiveDataTypes {
    static void main() {
        System.out.println("Hello world!");

        byte b = 10;
        short c = 200;
        int a = b + 23;
        long myLongValue = 456_789L;

        float myFloatValue = 23.56f;
        double myDoubleValue = 56.45;

        float sum = a + b + c + myLongValue + myFloatValue;

        System.out.println("b = " + b);
        System.out.println("a = " + a);
        System.out.println("short c = " + c);
        System.out.println("SUM = " + sum);

        float floatResult = myFloatValue / 3;
        System.out.println("floatResult = " + floatResult);

        double myNewDouble = 23.56;
        System.out.println(myNewDouble / 3);

        char char1 = 'A';
        char char2 = 'b';
        char char3 = '\n';
        char char4 = '"';

        char char5 = '\u00A9';
        System.out.println("Characters");
        System.out.println("Char1 = " + char1);
        System.out.println("Char2 = "+ char2);
        System.out.println("Char3 = " + char3);
        System.out.println("Char4 = " + char4);
        System.out.println("Char5 = " + char5);

        System.out.println("SUM of characters:");
        System.out.println(char1+char2+char3+char4+char5);
        System.out.println("chars: " + char1+char2+char3+char4+char5);

        boolean b1 = true;
        boolean b2 = false;

        String s = "some string" + " some other string";
        System.out.println(s);
    }
}
