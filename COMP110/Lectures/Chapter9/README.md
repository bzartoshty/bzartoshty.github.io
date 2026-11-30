# Chapter 09 Objects and Classes

The simplified 96-slide lecture covers classes, constructors, references,
encapsulation, object arrays, immutability, and a Rational case study.
The library examples use String and Random.

- [Slide PDF](Chapter9.pdf)
- [Editable PowerPoint](Chapter9.pptx)
- [Complete materials ZIP](Chapter09_Revised_Bundle.zip)
- [IntelliJ project ZIP](Chapter09_IntelliJ_Project.zip)
- [Java sources and slide index](Chapter09_Java_Examples/README.txt)

Extract the complete ZIP before opening the PowerPoint's Java links. Keep
Chapter09_Java_Examples beside the presentation. Direct Java links on the
course page also remain available in this chapter folder.

## Run the examples

Use Java 8 or newer. From Chapter09_Java_Examples, compile the source files:

```text
javac *.java
java RationalDriver
java SumRational
java MaxRational
```

For IntelliJ, extract its ZIP, open the Chapter09_IntelliJ folder, and choose
an installed JDK. The source root is Chapter09_Java_Examples.

## Rational case study

Rational uses only int fields and int calculations. The constructor reduces
fractions, keeps the denominator positive, and represents zero as 0/1.
Use small classroom values; arithmetic does not check for overflow.

A zero denominator prints a message and creates 0/1. Dividing by a zero
Rational prints a message and returns a new 0/1 object. Arithmetic otherwise
returns a new reduced Rational and leaves its operands unchanged.
equals(Rational) compares the reduced fields; compareTo returns -1, 0, or 1.
Object arguments are initialized Rational objects. No exception handling is used.

## Console examples

- RationalDriver prints 5/6, 1/6, 1/6, 3/2, 1/2, and true.
- SumRational accepts 1 through 10 terms. Input `3` produces
  `1/1 + 1/2 + 1/3 = 11/6`.
- MaxRational reads a positive count followed by small numerator/denominator
  pairs. Input `3 1 2 3 4 2 3` produces `3/4`.
- Negative fractions work too: `3 -1 2 -3 4 -2 3` produces `-1/2`.
- TestCircle: input `2` gives initial area 12.57, then changes the radius to 3.0.

Console input checks integer tokens and rejects zero denominators.

## Other examples

Circle, Rectangle, Counter, array, and immutability examples retain their
existing behavior. ImmutablePoint is a small user-defined class with two
primitive fields. CircleArrayAlgorithms demonstrates finding a maximum and
selection sort. Counter remains optional practice.
