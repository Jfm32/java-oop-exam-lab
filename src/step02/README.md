# Step 02 · Inheritance and polymorphism (Session 2)

**Purpose:** reuse through IS-A, and know what is decided at compile time and what at runtime.

**Build**
- `abstract class Person`: `Person(String name)`, `String getName()`, `abstract String describe()`
- `class Student extends Person`: `Student(String name, String major)`, `String getMajor()`; `describe()` gives `Ana, student in CS`
- `class Teacher extends Person`: `Teacher(String name, String subject)`; `describe()` gives `Leo, teacher of Math`
- `class Campus` with static methods:
  - `String[] describeAll(Person[] people)`
  - `int countStudents(Person[] people)` (use `instanceof`)
  - `String badge(Person p)` returns `VISITOR`
  - `String badge(Student s)` returns `STUDENT ` followed by the major

**Exam traps:** `super(...)` comes first in a constructor. Overriding is picked from the runtime object; overloading from the reference type.
