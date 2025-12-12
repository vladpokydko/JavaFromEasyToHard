package org.example.chapter2.lesson9;

public class IfElseStatement {
    static void main(String[] args) {
        int i = 10;

        {
            int k = 15;
            System.out.println("I = " + i);
            System.out.println("K = " + k);
        }


        int testScore = 95;

        System.out.println("You've got!");
        if (testScore >= 90) {

            System.out.println("an Excellent");
        } else if (testScore >= 75) {
            System.out.println("a good");
        } else if (testScore >= 60) {
            System.out.println("a statisfactory");
        } else {
            System.out.println("aa bad ");
        }
        System.out.println("mark");
    }
}
