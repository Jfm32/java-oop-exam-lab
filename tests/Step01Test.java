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
            b.read(20); b.read(-5); b.read(0);
            eq(20, b.getCurrentPage());
            b.read(999);
            eq(50, b.getCurrentPage());
        });
        test("count is shared by all books", () -> {
            int before = Book.getCount();
            new Book("A"); new Book("B", 2);
            eq(before + 2, Book.getCount());
        });
        finish();
    }
}
