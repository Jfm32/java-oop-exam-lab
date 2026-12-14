# Step 05 · Interfaces, Comparable, Comparator (Session 3)

**Purpose:** contracts (CAN-DO), one natural order, and any number of external orders.

**Build**
- `interface Lendable`: `boolean isAvailable()`, `boolean lend()`, and `default String status()` returning `IN` if available, else `OUT`
- `class Book implements Lendable, Comparable<Book>`: `Book(String title, int year)`, `getTitle()`, `getYear()`. `lend()` returns false if already lent. Natural order: title.
- `class Orders` with static methods returning `Comparator<Book>`:
  - `byYear()`: oldest first
  - `newestThenTitle()`: newest first, ties by title

**Exam traps:** never compare numbers by subtracting them; use `Integer.compare`. `reversed()` reverses the whole chain before it.
