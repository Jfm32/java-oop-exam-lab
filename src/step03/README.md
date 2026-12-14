# Step 03 · equals, hashCode, final (Session 2)

**Purpose:** make two objects with the same value count as one, including inside a `HashSet`.

**Build** `final class Isbn`:
- `private final String code`
- `Isbn(String code)`, `String getCode()`
- `equals(Object)` and `hashCode()` based on `code`
- `toString()` gives `ISBN 978`

**Exam traps:** the parameter of `equals` is `Object`, not `Isbn` (that would be overloading). Always override `hashCode` with it.
