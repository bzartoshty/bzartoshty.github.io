/* COMP 182 Lecture 02: runnable InheritanceDemo. Java 17+. */
import java.util.*;
public class InheritanceDemo {
    static String show(Animal a) { return "Animal: " + a.sound(); }
    static String show(Dog d) { return "Dog: " + d.sound(); }
    public static void main(String[] args) {
        Animal pet = new Dog();
        System.out.println(show(pet));
        System.out.println(pet.sound());
        if (pet instanceof Dog) ((Dog) pet).fetch();
        System.out.println(null instanceof Dog);
    }
}
