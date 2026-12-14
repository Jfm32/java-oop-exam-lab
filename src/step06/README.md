# Step 06 · Iterator and Iterable (Session 3)

**Purpose:** let callers loop over your object without seeing its internals.

**Build**
- `class Shelf implements Iterable<String>`: `Shelf(int capacity)`, `boolean add(String title)` (false when full), `int size()`, `iterator()`
  - Store the titles in a `String[]` and write the iterator yourself.
- `class Cleaner`: `static void removeShort(List<String> titles, int min)` removes every title shorter than `min`, using an `Iterator`

**Exam traps:** `next()` throws `NoSuchElementException` at the end. The index belongs to the iterator, not to the shelf. Removing inside a for-each breaks.
