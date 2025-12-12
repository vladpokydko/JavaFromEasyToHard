package org.example.chapter2.lesson6;

public class NumericTypeConversion {
    static void main() {
        byte b = 10;
        long myLongValue = 123_456_789_876_543_211_2L;
        float myFloatValue = 23.56f;
        short someShort = b;
        int someInt = someShort;

        someShort = (short) someInt;

        System.out.println("myLongValue = " + myLongValue);
        someInt = (int) myLongValue;
        System.out.println("someInt = " + someInt);
        System.out.println("someShort = " + someShort);


        double someDouble = myFloatValue;
        System.out.println("myFloatValue = " + myFloatValue);
        System.out.println("someDouble = " + someDouble);

        //без втрати точності
        double someIntToDouble = someInt;
        System.out.println("someInt = " + someInt);
        System.out.println("someIntToDouble = " + someIntToDouble);

        //без втрати точності
        double someLongToDouble = myLongValue;
        System.out.println("myLongValue = " + myLongValue);
        System.out.println("someLongToDouble = " + someLongToDouble);

        //втрата точності
        long someDoubleToLong = (long) someLongToDouble;
        System.out.println("someLongToDouble = " + someLongToDouble);
        System.out.println("someDoubleToLong = " + someDoubleToLong);
    }
}
