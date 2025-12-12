package org.example.chapter2.lesson7;

public class JavaOperators {

    static void main() {
//        + - / * %
        double a = 10;
        double b = 3;

        double c = a + b;
        double d = a - b;

        double e = a * b;
//        делится целое количество раз
        double f = a / b;
// остаток от деления
        double g = a % b;

        System.out.println("c = " + c);
        System.out.println("d = " + d);
        System.out.println("e = " + e);
        System.out.println("f = " + f);
        System.out.println("g = " + g);


        a = a + 5;
        System.out.println("new a = " + a);

        a += 5;
        //a *= 5;
        //a /= 5;
        System.out.println("new a = " + a);

        a++;
        System.out.println("new a = " + a);

        b--;
        System.out.println("new b = " + b);

        ++a;
        --b;
        System.out.println("new a = " + a);
        System.out.println("new b = " + b);

        double n = 7;
        double m = 7;

        double res1 = 2 * n++;
        double res2 = 2 * ++m;
        System.out.println("res1 = " + res1);
        System.out.println("res2 = " + res2);

        //== != > < <= >= %% || ?:

        int x = 3;
        int y = 5;
        int z = 8;

        // boolean boolVal = x == y;
//       boolean boolVal = y != z;
//       boolean boolVal = n != m;
        boolean boolVal = n >= m;
        System.out.println("boolVal = " + boolVal);
        boolean boolVal2 = y > z;

//       boolean resultBuolean = boolVal && boolVal2;
        boolean resultBuolean = boolVal || boolVal2;
        System.out.println("resultBoolean = " + resultBuolean);

        // true && true = true
        // true && false = false
        // true || false = true
        //false ||false = false

        //если true - возвращаем х, если false - то, что после двоеточия (у)
        //int res = x < y ? x : y;
        int res = (x > y) && (z > y) ? x : y;
        System.out.println("Ternary res =" + res);

        System.out.println(" NOT = " + !(x > y));


    }
}
