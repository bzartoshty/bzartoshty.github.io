CHAPTER 09: OBJECTS AND CLASSES - REVISED MATERIALS

Open ../Chapter9.pptx for the lecture.
The matching PDF contains the same slides, without speaker notes.
Keep Chapter09_Java_Examples beside the PowerPoint so its Java links work.
Extract the entire bundle before opening links. In PowerPoint editing view,
Ctrl+click a Java link. Your system chooses the application for .java files.


All examples use the default package and work with Java 8 or newer.
From Chapter09_Java_Examples:
  javac *.java
  java TestCircle
Model classes such as Circle, Rectangle, and Rational have no main method.
The IntelliJ folder contains the same sources, deck, and PDF.
PointObjectDemo uses java.awt.geom.Point2D from standard Java SE.

INPUT EXAMPLES
TestCircle: enter 2. Area is 12.57, then radius changes to 3.0.
SumRational: enter 3. Output: 1/1 + 1/2 + 1/3 = 11/6
MaxRational: enter 3 1 2 3 4 2 3. Output: 3/4
Console programs check the token type before reading a number.
Invalid input prints a message and ends that run.

BOUNDARY RULES
Circle and Rectangle: accept finite, nonnegative dimensions, including zero.
An invalid setter leaves the value unchanged. An invalid constructor dimension
keeps its initial value of 1.0. Calculated areas/perimeters must still fit in
double for finite results. The shared Circle count records constructions.
Counter: increment checks Integer.MAX_VALUE and leaves a full counter unchanged.
Rational: reduced int fields, positive denominator, zero represented as 0/1.
Invalid constructor arguments print a message and create 0/1.
Arithmetic uses long intermediates and explicit reduced int range checks.
Division by zero or an unrepresentable result prints a message and returns null.
Callers check returned references before using results. Object arguments to
Rational arithmetic/comparison must be non-null.
SumRational: 1 <= n <= 20, so every intermediate exact sum fits the int fields.
MaxRational: count is 1 through 1000. Both parts of each fraction must be from
-1000000 through 1000000, and the denominator cannot be zero.
Other small examples document non-null/initialized-array assumptions in comments.


SLIDE-TO-FILE INDEX
Slides 14: AutomaticCircle.java
Slides 10, 11, 13, 18, 19, 47, 52, 73: Circle.java
Slides 28: CircleAliasesDemo.java
Slides 61, 62: CircleArrayAlgorithms.java
Slides 57: CircleArrayDemo.java
Slides 16: ConstructorAvailabilityDemo.java
Slides 63, 64: CopyCircleArrayDemo.java
Slides 98: Counter.java
Slides 99: CounterDemo.java
Slides 42: DateObjectDemo.java
Slides 30: DefaultFields.java
Slides 31: DefaultFieldsDemo.java
Slides 72: FieldScopeDemo.java
Slides 67: ImmutablePoint.java
Slides 68: ImmutablePointDemo.java
Slides 69: ImmutableScores.java
Slides 70: ImmutableScoresDemo.java
Slides 92, 93, 94: MaxRational.java
Slides 44: PointObjectDemo.java
Slides 35: PrimitiveAndReferenceDemo.java
Slides 43: RandomObjectDemo.java
Slides 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88: Rational.java
Slides 89: RationalDriver.java
Slides 55: ReassignObjectDemo.java
Slides 36, 37, 38, 39, 40: Rectangle.java
Slides 15: RequiredRadius.java
Slides 48: StaticCircleDemo.java
Slides 7: StringObjectDemo.java
Slides 90, 91: SumRational.java
Slides 20: TestCircle.java
Slides 53: TestPassObject.java
Slides 41: TestRectangle.java
Slides 59, 60: TotalArea.java
