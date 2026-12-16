CHAPTER 3: SELECTIONS - REVEL-ALIGNED JAVA EXAMPLES

Use JDK 17 or newer. Open this folder as a separate Java project in IntelliJ,
or compile and run from a terminal:
  javac -d out *.java
  java -cp out GradeClassifier

Each file has a main method and can run independently. Some examples add
small helper methods to make the case-study calculations easy to test.
Modern switch statements and expressions need Java 14+; JDK 17+ runs all files.

Extract the complete bundle before opening the PowerPoint or PDF. Keep this
folder beside them. The Java links point to Chapter03_Java_Examples/Filename.java.
Use Ctrl+click in PowerPoint editing view, or click during a slide show.
Some PDF viewers restrict local-file links; open the Java folder directly if needed.
The PDF has slides only. PowerPoint speaker notes contain instructor answers.

INPUT AND ASSUMPTIONS
Use a period for decimal input and whitespace between tokens. Unless a file
explicitly handles malformed tokens, supply the numeric/boolean token requested.
GradeClassifier reads a score from 0 to 100. NestedIf reads age and true/false.
AdditionQuiz and SubtractionQuiz generate questions; enter the requested answer.
LotteryDemo now generates a random draw from 00 through 99 by default.
For repeatable testing: java -cp out LotteryDemo 37
Enter a guess such as 73. Inputs 8 and 08 both mean the integer 8; display is 08.
All lottery awards are hypothetical classroom amounts. No money is wagered.
ComputeAndInterpretBMI reads pounds and inches; positive finite input is required.
It uses Revel's adult textbook category labels as a selection exercise.
ComputeTax uses the HISTORICAL 2009 table in Revel, with all four filing statuses.
It is a programming example, not current tax guidance. Statuses: 0 single,
1 joint, 2 separate, 3 head of household. Income must be nonnegative and finite.
ChineseZodiac uses the textbook year % 12 mapping, rather than lunar-calendar dates.
Gross-pay rules are hypothetical exercise assumptions, not payroll law.
Leap-year examples use the Gregorian arithmetic rule on positive years.
TriangleClassifier accepts integer sides 1-1000000 before checking validity.

INTENTIONAL ERRORS FOR DISCUSSION
GradeOrderPitfall, IndependentGradesPitfall, SemicolonPitfall,
BooleanAssignmentPitfall, and DebugGradeTrace deliberately demonstrate errors.
DanglingElse is brace-free on purpose. SwitchFallThrough deliberately omits break.
Compiling with -Xlint:all produces one empty-statement warning and two fall-through
warnings in those teaching files. All 50 Java files compile successfully.
DebugGradeFixed provides the corrected boundary comparison for DebugGradeTrace.

VERIFICATION
152 Java execution checks passed. See ../TEST_RESULTS.txt.
Tests include all 24 filing-status/bracket combinations, exact bracket boundaries,
leading-zero and repeated-digit lottery inputs, grade boundaries, zero-divisor
guards, leap-year century cases, and correct/incorrect random-quiz responses.

SLIDE-TO-FILE INDEX AND SAMPLE INPUT
Slides 4: BooleanBasics.java
Slides 6: RelationalOperators.java
Slides 7: ComparisonQuiz.java
Slides 8: OneWayIf.java
  Sample input: 95
Slides 9, 10, 11: SimpleIfDemo.java
  Sample input: 10
Slides 12, 13: CircleAreaSelection.java
  Sample input: 2
Slides 15, 16, 19: GradeClassifier.java
  Sample input: 70
Slides 17: NestedIf.java
  Sample input: 20 false
Slides 20: GradeOrderPitfall.java
Slides 21: IndependentGradesPitfall.java
Slides 22: DanglingElse.java
Slides 23: BracedElse.java
Slides 24, 27: SemicolonPitfall.java
Slides 25: BooleanAssignmentPitfall.java
Slides 26: BooleanIdiom.java
Slides 28: RandomDigit.java
Slides 29, 34: RandomRangeCast.java
Slides 30: AdditionQuiz.java
  Input: answer the generated question.
Slides 31: SwapForSubtraction.java
Slides 32: SubtractionQuiz.java
  Input: answer the generated question.
Slides 35, 36, 37, 38: ComputeAndInterpretBMI.java
Slides 39, 40, 41, 42, 43: ComputeTax.java
Slides 47: LogicalOperators.java
Slides 48: TestBooleanOperators.java
  Sample input: 6
Slides 49: RangeCheck.java
  Sample input: 100
Slides 50: ShortCircuitAnd.java
  Sample input: 10 0
Slides 51: ShortCircuitTrace.java
Slides 52: DeMorganDemo.java
Slides 53: LogicalQuizCheck.java
Slides 55, 56, 57, 58: LeapYear.java
  Sample input: 1900
Slides 60, 61, 62, 63: LotteryDemo.java
  Sample input: 73
Slides 64: ClassicSwitch.java
  Sample input: 2
Slides 66, 67: SwitchFallThrough.java
  Sample input: 2
Slides 68: SharedCaseLabels.java
  Sample input: 2
Slides 69: ArrowSwitch.java
  Sample input: 2
Slides 70, 74: SwitchExpression.java
  Sample input: 2
Slides 71: CombinedCases.java
  Sample input: 6
Slides 72: YieldMonthDays.java
  Sample input: 2000 2
Slides 73: ChineseZodiac.java
Slides 75: ConditionalOperator.java
Slides 76, 77: ConditionalGuard.java
  Sample input: 10 0
Slides 79: ConditionPrecedence.java
Slides 80: AssociativityDemo.java
Slides 81: PrecedenceQuiz.java
Slides 83: DebugGradeTrace.java
Slides 84: DebugGradeFixed.java
Slides 86: GrossPay.java
  Sample input: 45 20
Slides 88, 89: TieredGrossPay.java
  Sample input: 55 20
Slides 90: Calculator.java
  Sample input: 5 / 2
Slides 93: TriangleClassifier.java
  Sample input: 3 4 5

NEW CASE-STUDY SAMPLE INPUTS
ComputeAndInterpretBMI.java: 140 65
ComputeTax.java: 0 10000
ChineseZodiac.java: 2027
DebugGradeFixed.java: 80
