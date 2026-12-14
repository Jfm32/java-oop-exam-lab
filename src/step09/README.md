# Step 09 · Generics and PECS (Session 4)

**Purpose:** write code once for many types, checked by the compiler.

**Build**
- `class Pair<T>`: `Pair(T first, T second)`, `getFirst()`, `getSecond()`, `Pair<T> swapped()` (returns a new pair)
- `class Stats<T extends Number>`: `void add(T value)`, `double total()`
- `class Tools` with static methods:
  - `first(List<T> list)` returns the first element
  - `max(List<T> list)` for comparable `T`; throws `NoSuchElementException` if empty
  - `double sum(source)` accepts a list of any kind of `Number`
  - `void fill(target, int n)` adds 1..n to a list of `Integer` or any supertype

Choose the wildcards yourself. A compile error in the test means a wildcard is wrong.

**Exam traps:** `List<Integer>` is not a `List<Number>`. No `new T()`, no `new T[10]`, no `List<int>`. Producer Extends, Consumer Super.
