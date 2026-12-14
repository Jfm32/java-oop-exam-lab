import java.util.*;

public class Step06Test extends Check {
    static Shelf shelf() {
        Shelf s = new Shelf(3); s.add("Dune"); s.add("Emma"); return s;
    }
    public static void main(String[] args) {
        test("built on an array, not on a collection", () -> {
            var fields = Arrays.asList(Shelf.class.getDeclaredFields());
            yes(fields.stream().anyMatch(f -> f.getType() == String[].class), "store titles in a String[]");
            yes(fields.stream().noneMatch(f -> Collection.class.isAssignableFrom(f.getType())), "no collections here");
        });
        test("capacity and size", () -> {
            Shelf s = shelf();
            yes(s.add("Ulysses"), "third book fits");
            yes(!s.add("Iliad"), "full shelf returns false");
            eq(3, s.size());
        });
        test("for-each visits only the filled slots", () -> {
            List<String> seen = new ArrayList<>();
            for (String t : shelf()) seen.add(t);
            eq(List.of("Dune", "Emma"), seen);
            yes(!new Shelf(5).iterator().hasNext(), "empty shelf has nothing");
        });
        test("iterators are independent and end properly", () -> {
            Shelf s = shelf();
            Iterator<String> a = s.iterator(), b = s.iterator();
            a.next(); a.next();
            eq("Dune", b.next());
            fails(NoSuchElementException.class, a::next);
        });
        test("safe removal while iterating", () -> {
            List<String> l = new ArrayList<>(List.of("a", "bb", "ccc", "d", "eeee"));
            Cleaner.removeShort(l, 3);
            eq(List.of("ccc", "eeee"), l);
        });
        finish();
    }
}
