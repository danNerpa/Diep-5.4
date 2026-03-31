/*
 * Name: Dan D
 * Date: 3/31/2026
 * Assignment SDC230 Week 5 PA – Extending & Overriding
 *
 * Cat class.
 */

public class Cat extends Animal {
    //properties
    private String Sound;

    //constructor
    public Cat(String name, int legs, String sound) {
        super(name, legs);
        Sound = sound;
    }

    //getter and setter
    public String getSound() {
        return Sound;
    }

    public void setSound(String sound) {
        Sound = sound;
    }

    //Print all the information of the Cat object
    @Override
    public void printAnimal() {
        System.out.printf("The Cat's name is %s, it has %d legs, and is making a %s sound.\n", getName(), getLegs(), Sound);
    }
}
