
public class Step01Test extends Check {
    public static void main(String[] args) {

        test("all fields are private", () -> privateFields(Book.class));

        test("constructors set the state", () -> {
            Book b = new Book("Dune", 400);
            eq("Dune", b.getTitle());
            eq(400, b.getPages());
            eq(0, b.getCurrentPage());
            eq(100, new Book("Emma").getPages());
        });

        test("read() protects the invariant", () -> {
            Book b = new Book("Dune", 50);

            b.read(20);
            eq(20, b.getCurrentPage());

            // Invalid values should throw exceptions
            boolean exceptionThrown = false;
            try {
                b.read(-5);
            } catch (IllegalArgumentException e) {
                exceptionThrown = true;
            }
            eq(true, exceptionThrown);

            exceptionThrown = false;
            try {
                b.read(0);
            } catch (IllegalArgumentException e) {
                exceptionThrown = true;
            }
            eq(true, exceptionThrown);

            exceptionThrown = false;
            try {
                b.read(999);
            } catch (IllegalArgumentException e) {
                exceptionThrown = true;
            }
            eq(true, exceptionThrown);

            // The page count should remain unchanged
            eq(20, b.getCurrentPage());
        });

        test("count is shared by all books", () -> {
            int before = Book.getCount();
            new Book("A");
            new Book("B", 2);
            eq(before + 2, Book.getCount());
        });

        finish();
    }
}

