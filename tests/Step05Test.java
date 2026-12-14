import java.util.*;

public class Step05Test extends Check {
    static List<Book> books() {
        return new ArrayList<>(List.of(new Book("Emma", 1815), new Book("Dune", 1965), new Book("Cosmos", 1965)));
    }
    static String titles(List<Book> list) {
        return String.join(",", list.stream().map(Book::getTitle).toList());
    }
    public static void main(String[] args) {
        test("interface with a default method", () -> {
            yes(Lendable.class.isInterface(), "Lendable must be an interface");
            yes(Lendable.class.getMethod("status").isDefault(), "status() must be a default method");
            Lendable b = new Book("Dune", 1965);
            eq("IN", b.status());
            yes(b.lend(), "first lend succeeds");
            yes(!b.lend(), "second lend fails");
            eq("OUT", b.status());
        });
        test("Comparable: natural order is by title", () -> {
            List<Book> l = books(); Collections.sort(l);
            eq("Cosmos,Dune,Emma", titles(l));
        });
        test("Comparator: by year", () -> {
            List<Book> l = books(); l.sort(Orders.byYear());
            eq("Emma", l.get(0).getTitle());
        });
        test("Comparator: newest first, then title", () -> {
            List<Book> l = books(); l.sort(Orders.newestThenTitle());
            eq("Cosmos,Dune,Emma", titles(l));
            l.add(new Book("Abc", 1700)); l.sort(Orders.newestThenTitle());
            eq("Cosmos,Dune,Emma,Abc", titles(l));
        });
        finish();
    }
}
