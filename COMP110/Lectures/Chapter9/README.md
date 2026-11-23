# Chapter 09: Objects and Classes

The revised 99-slide lecture follows the older Chapter 09 topic order and includes the reference-tracing and visibility diagrams, expanded Java examples, and traditional boundary checks.

- [Slides for reading or printing (PDF)](Chapter9.pdf)
- [Editable slides (PowerPoint)](Chapter9.pptx)
- [Complete materials (ZIP)](Chapter09_Revised_Bundle.zip)
- [IntelliJ project (ZIP)](Chapter09_IntelliJ_Project.zip)
- [Java source folder and slide index](Chapter09_Java_Examples/README.txt)

Extract the complete ZIP before opening the PowerPoint's Java links. Keep its source folder beside the presentation. On the website, each Java example also remains available directly in this chapter folder so existing course-page links keep working.

## Running the examples

Use Java 8 or newer. Compile these files together in their chapter folder:

```text
javac *.java
java TestCircle
```

The model classes have no main method. To use IntelliJ, extract its ZIP, open the folder containing Chapter09.iml, and choose an installed JDK if the configured SDK 25 is unavailable. The source root is Chapter09_Java_Examples.

## Console input

- TestCircle: enter 2. The initial area is 12.57, then the radius changes to 3.0.
- SumRational: enter 3. The result is 1/1 + 1/2 + 1/3 = 11/6.
- MaxRational: enter 3 1 2 3 4 2 3. The maximum is 3/4.

Console programs check token types before reading numbers and print a message before ending a run with invalid input.

## Boundary rules

Circle and Rectangle accept finite, nonnegative dimensions, including zero. An invalid setter keeps the current value. An invalid constructor dimension keeps its initial value of 1.0. Calculated areas and perimeters must still fit in double for finite results.

Counter checks Integer.MAX_VALUE before incrementing and keeps the count unchanged at the limit.

Rational reduces fractions into int fields with a positive denominator. Invalid constructor input prints a message and uses 0/1. Arithmetic uses long intermediates, reduces the result, and explicitly checks int limits. Division by zero or an unrepresentable result prints a message and returns null. Callers check the returned reference. Rational arithmetic and comparison require non-null operands.

SumRational accepts n from 1 through 20 so every intermediate exact sum fits in the int fields. MaxRational accepts a count from 1 through 1000 and numerator/denominator values from -1000000 through 1000000, with a nonzero denominator.

CircleArrayAlgorithms demonstrates finding the largest Circle and selection sort. Other array examples document their initialization and non-null assumptions. Counter is optional practice at the end of the lecture.
