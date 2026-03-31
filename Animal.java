/*
 * Name: Dan D
 * Date: 3/31/2026
 * Assignment SDC230 Week 5 PA – Extending & Overriding
 *
 * Animal class.
 */

public class Animal {
    //properties
    private String Name;
    private int Legs;

    //constructor
    public Animal(String name, int legs) {
        Name = name;
        Legs = legs;
    }

    //getter and setters
    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public int getLegs() {
        return Legs;
    }

    public void setLegs(int legs) {
        Legs = legs;
    }

    //Print all the information of the object
    public void printAnimal() {
        System.out.printf("This Animal's name is %s, and it has %d legs.\n", Name, Legs);
    }
}
