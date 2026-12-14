# Step 08 · Composite and deep clone (Session 3)

**Purpose:** treat one item and a group of items the same way; copy objects without sharing mutable state.

**Build**
- `interface Node`: `String name()`, `int pages()`
- `class Document implements Node`: `Document(String name, int pages)` (leaf)
- `class Folder implements Node`: `Folder(String name)`, `void add(Node child)`; `pages()` sums all descendants
- `class ReadingList implements Cloneable`: `void add(String title)`, `List<String> titles()`, `public ReadingList clone()`

**Exam traps:** no `instanceof` needed in `Folder`. `super.clone()` is shallow, so copy the list yourself.
