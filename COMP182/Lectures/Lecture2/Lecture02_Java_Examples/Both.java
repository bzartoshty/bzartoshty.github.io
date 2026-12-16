/* COMP 182 Lecture 02: Both. Java 17+. */
public class Both implements Left, Right {
    @Override public String label() { return Left.super.label(); }
}
