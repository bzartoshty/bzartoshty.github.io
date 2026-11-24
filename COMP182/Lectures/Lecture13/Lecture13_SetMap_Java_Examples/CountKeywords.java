import java.util.*;

import java.io.*;
/** Teaching scanner for ordinary Java source; rejects Unicode escape translation. */
public class CountKeywords{
    private static final Set<String> KEYWORDS = Set.of((
            "abstract assert boolean break byte case catch char class const continue " +
                    "default do double else enum extends final finally float for goto if " +
                    "implements import instanceof int interface long native new package private " +
                    "protected public return short static strictfp super switch synchronized " +
                    "this throw throws transient try void volatile while _").split(" "));
    public static int count(String source) {
        int count = 0;
        int i = 0, n = source.length();
        while (i < n) {
            if (source.startsWith("//",i)) { // single-line comment
                i += 2; while (i < n && source.charAt(i) != '\n' && source.charAt(i) != '\r') i++; // skip to end of line
            } else if (source.startsWith("/*",i)) { // multi-line comment
                int end = source.indexOf("*/",i+2); i = end < 0 ? n : end+2; // skip to end of comment
            } else if (source.startsWith("\"\"\"",i)) { // multi-line string literal
                i += 3;
                while (i < n && !source.startsWith("\"\"\"",i)) { // skip to end of string literal
                    if (source.charAt(i) == '\\') i = Math.min(n,i+2); else i++; // skip escaped character
                }
                i = Math.min(n,i+3);
            } else if (source.charAt(i) == '"' || source.charAt(i) == '\'') { // string or character literal
                char quote = source.charAt(i++); // remember the quote character
                while (i < n) { // skip to end of literal
                    char c = source.charAt(i++);
                    if (c == '\\' && i < n) i++;
                    else if (c == quote) break;
                }
                /* codePointAt(i) returns the code point at the specified index,
                 * which is useful for handling Unicode characters that may be represented by more than one char.
                 * This allows the method to correctly identify the start of an identifier even if it begins with a Unicode character.
                 */
            } else if (Character.isJavaIdentifierStart(source.codePointAt(i))) { // identifier
                int start = i; i += Character.charCount(source.codePointAt(i));
                while (i < n && Character.isJavaIdentifierPart(source.codePointAt(i))) // identifier part
                    i += Character.charCount(source.codePointAt(i));
                String token = source.substring(start,i); //  extract the identifier

                if (KEYWORDS.contains(token)) {
                    System.out.println("Identifier: " + token);
                    count++; // increment count if it's a keyword
                }
            } else i++;
        }
        return count;
    }
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        System.out.print( "Enter the path to the Java source file: ");
        String source = scanner.next();
        scanner.close();
        try {
            File inputFile = new File(source);
            if (!inputFile.exists()) {
                System.err.println("File not found: " + source);
                return;
            }
            Scanner input = new Scanner(inputFile);
            source = input.useDelimiter("\\Z").next();  /* "\\Z" is a regex that matches the end of the input, effectively reading the entire file as a single string */
            input.close();
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
            return;
        }
        int counts = count(source);
        System.out.println("Number of keywords in the file: " + counts);

    }
}

