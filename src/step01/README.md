# Step 01 · Encapsulation, constructors, static (Session 1)

**Purpose:** an object protects its own state. Classic exam task: turn a UML box into Java.

**Build** `Book.java` in this folder:

    Book
    ------------------------------------
    - title : String
    - pages : int
    - currentPage : int
    - count : int                {static}
    ------------------------------------
    + Book(title : String, pages : int)
    + Book(title : String)
    + read(n : int) : void
    + getTitle() : String
    + getPages() : int
    + getCurrentPage() : int
    + getCount() : int           {static}

**Rules**
- `currentPage` starts at 0. `Book(title)` means 100 pages; use `this(...)`.
- `read(n)` ignores `n <= 0` and never goes past the last page.
- `count` is the number of books created so far.

**Exam traps:** a static field has one copy per class. A static method has no `this`. Writing any constructor removes the default one.
