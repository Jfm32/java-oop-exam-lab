# Step 10 · Mock exam: collections and everything else (Sessions 1-4)

**Purpose:** choose the right collection for each need. Try it in 45 minutes without the slides.

**Build** `class UnavailableException extends Exception` and `class Library`:

| Method | Behaviour |
|---|---|
| `boolean addMember(String name)` | false if already a member |
| `List<String> members()` | alphabetical; callers cannot change the library through it |
| `void addBook(String isbn, String title)` | registers a book |
| `void borrow(String member, String isbn)` | unknown member or isbn: `IllegalArgumentException`; already out: `UnavailableException` |
| `void reserve(String member, String isbn)` | join the waiting line of a borrowed book |
| `void giveBack(String isbn)` | the next person in line gets it at once (counts as a loan) |
| `String holderOf(String isbn)` | `null` if on the shelf |
| `Map<String, Integer> borrowCounts()` | member to total loans, sorted by name, borrowers only |
| `String topMember()` | most loans, ties alphabetical, `null` if no loans |

Also `class Words`: `static Map<String, Integer> count(String[] words)`, ignoring case, lowercase keys, sorted.

**Think first:** which of `Set`, `Map`, `Queue` fits each need, and `Hash` or `Tree`?
