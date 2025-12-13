package org.example.chapter3.Lesson17OOPPart1;

public class Main {
    static void main(String[] args) {

        System.out.println("Dog's count "+Dog.getDogCount());

        Dog labrador = new Dog();
        labrador.setPaws(4);
        labrador.setTail(1);
        labrador.setName("Charlie");
        labrador.setBreed("Labrador");
        labrador.setSize("Average");
        labrador.bite();

        Dog sheppard = new Dog();
        sheppard.setPaws(4);
        sheppard.setTail(1);
        sheppard.setName("Mike");
        sheppard.setBreed("Sheppard");
        sheppard.setSize("Big");
        sheppard.bite();

        Dog doberman = new Dog();
        doberman.setPaws(4);
        doberman.setTail(1);
        doberman.setName("Jack");
        doberman.setBreed("Doberman");
        doberman.setSize("Big");
        doberman.bite();



//        System.out.println("Lab's name is " + labrador.getName());
//        System.out.println("SHeppard's name is " + sheppard.getName());
//        System.out.println("Lab has " + labrador.getPaws() + " paws");

    }
}
