import java.util.*;
import java.io.*;
import java.io.IOException;
public class CountOccurrenceOfWords {
   public static Map<String,Integer> count(String text) {
      Map<String,Integer> counts = new TreeMap<>();
      for (String word : text.toLowerCase().split("[^\\p{L}]+")){ // split on non-letter 
         if (!word.isEmpty()) counts.merge(word,1,Integer::sum);
      }
      return counts;
   }
   public static void main(String[] args) throws IOException {
      Scanner scanner = new Scanner(System.in);
      System.out.print("Enter the text: ");
      String fileName = scanner.nextLine();
      scanner.close();
      String text;
      try {
         File file = new File(fileName);
         if (!file.exists()) {
            System.err.println("File not found: " + fileName);
            return;
         }
         Scanner fileScanner = new Scanner(file);
         text = fileScanner.useDelimiter("\\Z").next(); /* "\\Z" is a regex that matches the end of the input, effectively reading the entire file as a single string */
         fileScanner.close();
      } catch (Exception e) {
         System.err.println("Error occurred while reading the file: " + e.getMessage());
         return;
      }
   
      for (Map.Entry<String, Integer> entry : count(text).entrySet()) {
         System.out.println(entry.getKey() + " = " + entry.getValue());
      }
   }
}
