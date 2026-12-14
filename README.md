# Java OOP exam lab

Ten exercises covering the four course sessions. You write the code; GitHub Actions checks it.

## Purpose
Exams ask you to write classes from a description and to explain how Java behaves. Each step gives you a specification (`src/stepNN/README.md`) and automatic checks (`tests/`) for both behaviour and design: private fields, abstract or final classes, checked exceptions, wildcards.

## Start
1. Create an empty repository on GitHub.
2. In this folder:

       git init -b main
       git add .
       git commit -m "Start exam lab"
       git remote add origin https://github.com/YOUR_NAME/YOUR_REPO.git
       git push -u origin main

3. Open the **Actions** tab. Every step is red at first: that is expected.
4. Pick a step, read its README, write the `.java` files **in that folder** (no `package` line), then commit and push.

## Check locally (JDK 21)
    java Run.java 1      # one step
    java Run.java all    # everything

## Steps
| # | Topic | Session |
|---|---|---|
| 01 | Encapsulation, constructors, static, UML to code | 1 |
| 02 | Abstract classes, polymorphism, overloading | 2 |
| 03 | equals, hashCode, final | 2 |
| 04 | Enum, varargs | 2 |
| 05 | Interfaces, Comparable, Comparator | 3 |
| 06 | Iterator, Iterable | 3 |
| 07 | Exceptions, try-with-resources | 3 |
| 08 | Composite, deep clone | 3 |
| 09 | Generics, bounds, wildcards | 4 |
| 10 | Mock exam: collections | 1-4 |

## Reading the results
Open a run, then the **verify** job: each step has its own tick or cross, and `FAIL` lines say what was expected. The run's summary page shows the scoreboard. A green run means 10/10.

## Rules for useful practice
- Do not edit `tests/`, `Run.java` or the workflow.
- Before looking at a solution, explain the error message in your own words.
- Some exam topics are better drawn or said than tested: redo the UML relationships (association, aggregation, composition, inheritance, realization) by hand.
