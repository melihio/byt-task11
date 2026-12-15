# LabRefactorTasks

## ex1 (Matcher)
- Smells: Long Method, Comments, unused empty constructor.
- Bug: `match()` mutated the caller's `actual` array in place before checking array lengths.
- Refactoring: Extract Method (`entriesMatch`), checked length first, replaced in-place mutation with `Math.min`, removed redundant comments and constructor.
- Files: `src/ex1/Matcher.java`, `src/ex1/MatcherTest.java`.

## ex2 (Configuration)
- Smells: Duplicated Code, Long Method, Data Class (public fields).
- Bugs: non-numeric values threw `NumberFormatException` instead of `ConfigurationException`; failed `load()` left fields partially updated; test used deprecated `StringBufferInputStream`.
- Refactoring: Extract Method (`readPositiveInt`, `readMultiple`), Encapsulate Field (`private` fields + getters), wrapped `NumberFormatException` in `ConfigurationException`, assigned fields only after all checks pass, switched test to `ByteArrayInputStream`.
- Files: `src/ex2/Configuration.java`, `src/ex2/ConfigurationTest.java`.

## ex3 (Expression)
- Smells: Repeated Switches (`switch (op)`), Primitive Obsession (`char op`), Temporary Field (`constant` vs `left`/`right`).
- Refactoring: Replace Type Code with Subclasses, Replace Conditional with Polymorphism. Made `Expression` an interface and split it into `ConstantExpression`, abstract `BinaryExpression`, `AdditionExpression`, `SubtractionExpression`, `MultiplicationExpression`, and `DivisionExpression`.
- Files: `src/ex3/Expression.java`, `ConstantExpression.java`, `BinaryExpression.java`, `AdditionExpression.java`, `SubtractionExpression.java`, `MultiplicationExpression.java`, `DivisionExpression.java`, `src/ex3/ExpressionTest.java`.

## ex4 (Person and Clients)
- Smells: Data Class (`Person`), Feature Envy, Inappropriate Intimacy, Duplicated Code, Shotgun Surgery (Clients 2, 3, 4 duplicated `"last, first [middle]"` formatting and null check).
- Refactoring: Encapsulate Field on `Person` (`private final` fields + getters), Move Method (`formatFullName`, `formatLastFirst`, `toString`), updated `Client1` to `Client4` to delegate to `Person`.
- Files: `src/ex4/Person.java`, `Client1.java`, `Client2.java`, `Client3.java`, `Client4.java`, `src/ex4/PersonClientsTest.java`.

## ex5 (CsvWriter)
- Smells: Divergent Change (CSV formatting rules mixed with hardcoded `System.out` I/O).
- Bug: `CsvWriterTest` had no assertions because output went directly to `System.out`.
- Refactoring: Extract Class (`CsvFormatter` for line and field formatting/quoting), injected `Writer` into `CsvWriter` (kept default `System.out` constructor), updated `CsvWriterTest` to assert output using `StringWriter`.
- Files: `src/ex5/CsvFormatter.java`, `src/ex5/CsvWriter.java`, `src/ex5/CsvWriterTest.java`.

## ex6 (TicTacToe)
- Smells: Duplicated Code (`winner()` win checks and `suggestMove()` loops), Comments, Primitive Obsession / magic numbers (`9`, `-1`, `'-'`), exposed mutable `public StringBuffer board`.
- Refactoring: Replace Magic Number with Symbolic Constant (`EMPTY`, `NO_MOVE`, `BOARD_SIZE`, `WINNING_LINES`), simplified `winner()` with `isWinningLine()`, Extract Method (`findWinningMove`, `findFirstEmpty`), Encapsulate Field (`private final String board` + `getBoard()`).
- Files: `src/ex6/TicTacToe.java`, `src/ex6/TicTacToeTest.java`.

All 18 JUnit tests pass.
