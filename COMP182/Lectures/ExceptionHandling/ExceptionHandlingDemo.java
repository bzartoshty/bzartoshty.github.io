import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * COMP 182 - Input validation, file I/O, and finally.
 *
 * Compile: javac ExceptionHandlingDemo.java
 * Run:     java ExceptionHandlingDemo
 *
 * Try entering hello before entering an integer.
 * This program creates or replaces exception-demo-data.txt in the
 * working directory. In IntelliJ, check Run > Edit Configurations
 * to see the working directory.
 */
public class ExceptionHandlingDemo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("1. INPUT CHECK");
        int number = readInteger(input);
        System.out.println("Accepted: " + number);

        System.out.println("\n2. FILE I/O CHECK");
        System.out.println("Working directory: "
                + System.getProperty("user.dir"));

        String fileName = "exception-demo-data.txt";
        if (writeFile(fileName, number)) {
            readFile(fileName);
        }

        // Leave this file absent to test the missing-file catch block.
        readFile("missing-demo-file.txt");

        System.out.println("\n3. FINALLY TESTS");
        testFinally(2);  // Successful division: catch is skipped.
        testFinally(0);  // Failed division: catch runs.

        System.out.println("\nProgram finished.");
    }

    public static int readInteger(Scanner input) {
        while (true) {
            try {
                System.out.print("Enter an integer: ");
                return input.nextInt();
            } catch (InputMismatchException ex) {
                System.out.println("Invalid input. Please enter an integer.");
                input.nextLine(); // Discard the invalid input line.
            }
        }
    }

    public static boolean writeFile(String fileName, int number) {
        // try-with-resources closes the writer automatically.
        try (PrintWriter output = new PrintWriter(fileName)) {
            output.println("Number entered: " + number);
            output.println("File writing succeeded.");

            // PrintWriter records write errors instead of throwing IOException.
            if (output.checkError()) {
                System.out.println("An error occurred while writing the file.");
                return false;
            }

            System.out.println("Created: " + fileName);
            return true;
        } catch (FileNotFoundException ex) {
            System.out.println("Cannot open the output file: " + fileName);
            return false;
        } finally {
            System.out.println("finally: File-writing attempt finished.");
        }
    }

    public static void readFile(String fileName) {
        System.out.println("\nReading: " + fileName);

        // try-with-resources closes the scanner automatically.
        try (Scanner file = new Scanner(new File(fileName))) {
            while (file.hasNextLine()) {
                System.out.println(file.nextLine());
            }

            // Scanner records an I/O error encountered while reading.
            if (file.ioException() != null) {
                System.out.println("An error occurred while reading the file.");
            }
        } catch (FileNotFoundException ex) {
            System.out.println("Cannot open the input file: " + fileName);
        } finally {
            System.out.println("finally: File-reading attempt finished.");
        }
    }

    public static void testFinally(int divisor) {
        System.out.println("\nDivisor: " + divisor);

        try {
            System.out.println("Result: " + (10 / divisor));
        } catch (ArithmeticException ex) {
            System.out.println("catch: Cannot divide by zero.");
        } finally {
            System.out.println("finally: Division attempt finished.");
        }

        System.out.println("Execution continues after try/catch/finally.");
    }
}

