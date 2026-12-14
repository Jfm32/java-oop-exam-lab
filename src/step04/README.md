# Step 04 · Enum and varargs (Session 2)

**Purpose:** type-safe constants carrying data, and methods taking any number of arguments.

**Build**
- `enum Category`: `NOVEL` (21 days), `SCIENCE` (14), `MAGAZINE` (7), in this order, with `int loanDays()`
- `class Loans`: `static int totalDays(Category... categories)`

**Exam traps:** varargs is an array inside the method, must be the last parameter, and there is at most one. An enum constructor is implicitly private.
