/*
 * Name: Dan D
 * Date: 3/31/2026
 * Assignment SDC230 Week 5 PA – Extending & Overriding
 *
 * Main application (program) class.
 */

public class App {
    public static void main(String[] args) throws Exception {
        //Print a header line
        System.out.println();
        System.out.println("Dan D - Week 5 PA - Extending & Overriding\n");

        //Instantiate objects
        Animal a = new Animal("Roo", 2);
        Cat c = new Cat("Fluffy", 4, "meow");

        //Print the object information
        a.printAnimal();
        c.printAnimal();

        //Update the objects
        a.setName("Flipper");
        a.setLegs(0);
        c.setName("Garfield");
        c.setSound("I'm HUNGRY");

        //Print the updated information
        a.printAnimal();
        c.printAnimal();
    }
}
