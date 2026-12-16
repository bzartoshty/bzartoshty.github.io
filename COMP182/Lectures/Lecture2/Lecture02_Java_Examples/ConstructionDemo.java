/* COMP 182 Lecture 02: runnable ConstructionDemo. Java 17+. */
import java.util.*;
public class ConstructionDemo {
    static class Base {
        private final String name;
        protected Base(String name) { this.name = name; System.out.println("Base: " + name); }
        public String getName() { return name; }
    }
    static class Child extends Base {
        Child() { super("child"); System.out.println("Child"); }
    }
    public static void main(String[] args) { System.out.println(new Child().getName()); }
}
