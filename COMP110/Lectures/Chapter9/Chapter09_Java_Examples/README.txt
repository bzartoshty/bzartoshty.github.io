CHAPTER 09 - OBJECTS AND CLASSES - SIMPLIFIED

Open Chapter9.pptx for the lecture.
Chapter9.pdf contains the same slides without speaker notes.
Keep Chapter09_Java_Examples beside the deck so the relative Java links work.
Extract the whole bundle before opening links. In PowerPoint editing view,
Ctrl+click a Java link. Java 8 or newer is sufficient.

The library examples use String and Random. ImmutablePoint remains as a
small user-defined immutable class with two primitive fields.

RATIONAL CASE STUDY
Rational uses int fields and int calculations, reduces fractions, keeps the
denominator positive, and represents zero as 0/1. Use small classroom values.
There is no overflow handling. A zero denominator prints a message and uses
0/1. Dividing by a zero Rational prints a message and returns a new 0/1.
Object arguments are initialized Rational objects. equals(Rational) compares
the reduced fields; it is an overload, without Object casts or hash codes.
No exception handling is used.

COMPILE AND RUN
From Chapter09_Java_Examples:
  javac *.java
  java RationalDriver
  java SumRational
  java MaxRational

SumRational: use 1 through 10 terms. Input 3 produces:
  1/1 + 1/2 + 1/3 = 11/6
MaxRational: enter a positive count, then small numerator/denominator pairs.
  Input: 3 1 2 3 4 2 3
  Output: 3/4
  Input: 3 -1 2 -3 4 -2 3
  Output: -1/2
Console input checks token types and rejects zero denominators.
Other Circle, Rectangle, Counter, array, and immutability examples retain
their existing behavior. Counter is optional practice.

SLIDE-TO-FILE INDEX
Slides 14: AutomaticCircle.java
Slides 10, 11, 13, 18, 19, 45, 50, 73: Circle.java
Slides 28: CircleAliasesDemo.java
Slides 59, 60: CircleArrayAlgorithms.java
Slides 55: CircleArrayDemo.java
Slides 16: ConstructorAvailabilityDemo.java
Slides 63, 64: CopyCircleArrayDemo.java
Slides 95: Counter.java
Slides 96: CounterDemo.java
Slides 30: DefaultFields.java
Slides 31: DefaultFieldsDemo.java
Slides 72: FieldScopeDemo.java
Slides 67: ImmutablePoint.java
Slides 68: ImmutablePointDemo.java
Slides 69: ImmutableScores.java
Slides 70: ImmutableScoresDemo.java
Slides 89, 90, 91: MaxRational.java
Slides 35: PrimitiveAndReferenceDemo.java
Slides 42: RandomObjectDemo.java
Slides 76, 77, 78, 79, 80, 81, 82, 83, 84, 85: Rational.java
Slides 86: RationalDriver.java
Slides 53: ReassignObjectDemo.java
Slides 36, 37, 38, 39, 40: Rectangle.java
Slides 15: RequiredRadius.java
Slides 46: StaticCircleDemo.java
Slides 7: StringObjectDemo.java
Slides 87, 88: SumRational.java
Slides 20: TestCircle.java
Slides 51: TestPassObject.java
Slides 41: TestRectangle.java
Slides 57, 58: TotalArea.java
