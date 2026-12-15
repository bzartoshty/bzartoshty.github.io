/*
 * Instructor: Bahram Zartoshty
 * COMP 110 and COMP 110L
 * Chapter 1: Introduction to Computers, Programs, and Java
 *
 * Save as Chapter01Examples.java.
 * Compile: javac Chapter01Examples.java
 * Run:     java Chapter01Examples
 *
 * IntelliJ IDEA: create a Java project with a configured JDK, place this
 * file in the source folder, and run Chapter01Examples.main.
 *
 * These original teaching examples accompany the updated Chapter 1 slides.
 * Variable declarations and arithmetic preview later course material.
 */
public class Chapter01Examples {
    public static void main(String[] args) {
        // Example 1: A message enclosed in double quotes is a string literal.
        // Each println statement ends its output with a line break.
        System.out.println("Example 1: A first Java application");
        System.out.println("Welcome to Java!");
        System.out.println();

        // Example 2: print continues on the same line.
        // The space after COMP belongs to the first string literal.
        System.out.println("Example 2: print and println");
        System.out.print("COMP ");
        System.out.println("110");
        System.out.println("Java");
        System.out.println();

        // Example 3: Quotation marks distinguish text from an expression.
        // The first statement prints the characters 6 + 4.
        // The second statement calculates and prints the sum, 10.
        System.out.println("Example 3: Text and arithmetic");
        System.out.println("6 + 4");
        System.out.println(6 + 4);
        System.out.println();

        // Example 4: Original practice aligned with the console-output topic.
        System.out.println("Example 4: Console output practice");
        System.out.println("Ready for COMP 110!");
        System.out.print("Java ");
        System.out.println("practice");
        System.out.println(2 + 5);
        System.out.println();

        // Example 5: A byte contains 8 bits.
        // Three bits have 2 * 2 * 2, or 8, possible patterns.
        // Multiplication uses *. In Java, ^ does not mean exponentiation.
        System.out.println("Example 5: Bits and bytes");
        System.out.print("Bits in 24 bytes: ");
        System.out.println(24 * 8);
        System.out.print("Bits in 12 bytes: ");
        System.out.println(12 * 8);
        System.out.print("Possible patterns in 3 bits: ");
        System.out.println(2 * 2 * 2);
        System.out.println();

        // Example 6: The right-hand expression supplies the assigned value.
        // double holds floating-point values. Math.PI is a library constant.
        // For radius 5, the correct area is approximately 78.54 square units.
        System.out.println("Example 6: Circle area");
        double radius = 5.0;
        double area = radius * radius * Math.PI;
        System.out.print("Radius: ");
        System.out.println(radius);
        System.out.print("Area in square units: ");
        System.out.println(area);
        System.out.println();

        // Example 7: A wrong formula can compile and run successfully.
        // Compare the incorrect result with the correct area printed above.
        System.out.println("Example 7: A logic error");
        System.out.print("Incorrect circle area using radius * Math.PI: ");
        System.out.println(radius * Math.PI);
        System.out.println("The formula needs radius multiplied by itself.");

        /*
         * Discussion examples are comments so the complete file runs normally.
         * Experiment with one change at a time, then restore the working code.
         *
         * Compile-time error: a string literal needs both quotation marks.
         *     System.out.println("Welcome to Java!);
         * Correct statement:
         *     System.out.println("Welcome to Java!");
         *
         * Runtime failure: these statements compile, but executing the division
         * throws ArithmeticException. Do not uncomment during a normal run.
         *     int divisor = 0;
         *     System.out.println(8 / divisor);
         *
         * Main method: this program uses the conventional entry point
         *     public static void main(String[] args)
         *
         * Class and file names are case sensitive. After editing, save the file,
         * compile it again, and run the updated class.
         */
    }
}
