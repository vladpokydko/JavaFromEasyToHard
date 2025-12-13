package org.example.chapter3.Lesson17OOPPart1;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class Dog {
    private static int dogCount;

    private int paws = 4;
    private int tail = 1;
    private String name;
    private String breed;
    private String size;

    public Dog(){
        dogCount++;
        System.out.println("Dog's count is " + dogCount);
    }

    public static int getDogCount(){
        return dogCount;
    };

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setPaws(int paws) {
        if (paws == 4) {
            this.paws = paws;
        } else {
            this.paws = 4;
            System.out.println("User tried to assign " + paws + " paws for a dog");
            System.out.println("Correct number is 4");
        }
    }

    public int getPaws() {
        return paws;
    }

    public int getTail() {
        return tail;
    }

    public void setTail(int tail) {
        if (tail == 1) {
            this.tail = tail;
        } else {
            this.tail = 1;
            System.out.println("User tried to assign " + tail + " tails for a dog");
            System.out.println("Correct number is 1");
        }
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        if (size.equalsIgnoreCase("Big") ||
                size.equalsIgnoreCase("Average") ||
                size.equalsIgnoreCase("Small")) {
            this.size = size;
        } else {
            System.out.println("Size should be one of these: Big, Average or Small");
        }
    }

    public void bark() {
        if (size.equalsIgnoreCase("Big")) {
            System.out.println("Wof-wof");
        } else if (size.equalsIgnoreCase("Average")) {
            System.out.println("Raf-Raf");
        } else {
            System.out.println("Tiaf-tiaf");
        }
    }


    public void bite() {
        if (dogCount>2){
            System.out.println("Dog's are biting you");
        } else {
            bark();
        }
    }
}
