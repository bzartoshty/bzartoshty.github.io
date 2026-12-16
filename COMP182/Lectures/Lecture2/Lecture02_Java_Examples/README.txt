LECTURE 02 JAVA EXAMPLES - COMP 182

Keep this folder beside Lecture02_Enhanced_Notes_Print.pptx.
In PowerPoint editing view, Ctrl+click the blue Java link. During a slide show,
click it normally. PowerPoint may ask whether to open a linked local file.
Extract the complete ZIP before opening the PowerPoint.

Use JDK 17 or newer. From this Java folder, compile all supporting classes:
  javac -d out *.java access/base/*.java access/client/*.java
Run a demo by class name, for example:
  java -cp out GeometryDemo
  java -cp out RationalDemo
  java -cp out access.client.ProtectedAccessDemo

In IntelliJ, open this folder as a Java project, select a JDK 17+ SDK, and mark
the folder as Sources Root if necessary. Run a class whose name ends in Demo.
Some links open supporting class/interface files such as Circle.java or
Measurable.java. These files compile with the demos; they do not have main methods.
The Rational example uses bounded int fields and checked long intermediates.
The comment in ProtectedAccessDemo shows a prohibited access; it remains commented.
No stack or list implementation is included. Examples use regular arrays.

SLIDE LINKS
4: EncapsulationDemo.java
5: EncapsulationDemo.java
6: GeometryDemo.java
7: InheritanceDemo.java
8: ConstructionDemo.java
9: ConstructionDemo.java
10: InheritanceDemo.java
11: InheritanceDemo.java
12: ConstructionDemo.java
13: ObjectMethodsDemo.java
14: ObjectMethodsDemo.java
15: ObjectMethodsDemo.java
16: InheritanceDemo.java
17: InheritanceDemo.java
18: InheritanceDemo.java
19: access/client/ProtectedAccessDemo.java
20: access/client/ProtectedAccessDemo.java
21: EncapsulationDemo.java
22: GeometryDemo.java
23: GeometricObject.java
24: Circle.java
25: Rectangle.java
26: GeometryDemo.java
27: GeometryDemo.java
28: NumberDemo.java
29: CalendarDemo.java
30: InterfaceDemo.java
31: Measurable.java
32: Plot.java
33: Measurable.java
34: Both.java
35: InterfaceDemo.java
36: ComparableDemo.java
37: ComparableRectangle.java
38: ArraysDemo.java
39: ComparableDemo.java
40: ComparableDemo.java
41: CopyDemo.java
42: Scores.java
43: CopyDemo.java
44: InterfaceDemo.java
45: GeometryDemo.java
46: Rational.java
47: Rational.java
48: RationalDemo.java
49: RationalDemo.java
50: Rational.java
51: Rational.java
52: RationalDemo.java
53: InterfaceDemo.java
54: GeometryDemo.java

RUNNABLE DEMOS AND EXPECTED OUTPUT

EncapsulationDemo
1
[9, 2]

ConstructionDemo
Base: child
Child
child

InheritanceDemo
Animal: woof
woof
fetch
false

ObjectMethodsDemo
COMP 182
false
true
true
true

GeometryDemo
blue
12.566370614359172
green
12.0
null
Rejected negative radius

NumberDemo
5.5

CalendarDemo
2027
4
10

InterfaceDemo
50.0
true
false
left

ComparableDemo
1.0
6.0
12.0

ArraysDemo
[2, 6, 9]
1

CopyDemo
true
9
false
1

RationalDemo
1/2
1/2
0/1
5/6
1/6
1/6
3/2
-1
true
0
Rejected zero denominator

access.client.ProtectedAccessDemo
7
