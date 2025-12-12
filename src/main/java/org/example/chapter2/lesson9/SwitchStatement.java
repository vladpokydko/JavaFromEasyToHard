package org.example.chapter2.lesson9;

public class SwitchStatement {
    static void main() {
        String dayOfTheWeek = "SUnday";
        switch (dayOfTheWeek.toLowerCase()) {
            case "monday":
                System.out.println("this is a first working day");
                break;
            case "tuesday":
                System.out.println("this is a second working day");
                break;
            case "wednesday":
                System.out.println("this is a third working day");
                break;
            case "thursday":
                System.out.println("this is a fourth working day");
                break;
            case "friday":
                System.out.println("this is a fifth working day");
                break;
            case "saturday": case "sunday":
                System.out.println("finally weekend");
                break;
            default:
                System.out.println("Not a day of the week");
        }
        System.out.println("Final string");
    }
}
