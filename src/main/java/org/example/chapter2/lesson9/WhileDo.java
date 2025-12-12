package org.example.chapter2.lesson9;

public class WhileDo {
    static void main() {
        int finalBalance = 100000;
        double currentBalance = 0;
        int payment = 1000;
        int years = 0;
        double interestRate = 0.1;

//        while (currentBalance < finalBalance){
//            currentBalance+=payment;
//            currentBalance = currentBalance + currentBalance*interestRate;
//            years++;
//            System.out.println("Year " + years + " - " + currentBalance);
//        }

        //чтобы хотя бы раз выполнилось:
        do {
            currentBalance += payment;
            currentBalance = currentBalance + currentBalance * interestRate;
            years++;
            System.out.println("Year " + years + " - " + currentBalance);
        } while (currentBalance < finalBalance && years < 15);
    }
}
