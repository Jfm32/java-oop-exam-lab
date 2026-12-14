import java.util.*;

public class Step10Test extends Check {
    static Library lib() {
        Library l = new Library();
        l.addMember("Zoe"); l.addMember("Ana"); l.addMember("Leo");
        l.addBook("1", "Dune"); l.addBook("2", "Emma");
        return l;
    }
    public static void main(String[] args) {
        test("members are unique, sorted and protected", () -> {
            Library l = lib();
            yes(!l.addMember("Ana"), "duplicate member");
            try { l.members().clear(); } catch (UnsupportedOperationException ignored) { }
            eq(List.of("Ana", "Leo", "Zoe"), l.members());
            privateFields(Library.class);
        });
        test("borrowing rules", () -> {
            yes(UnavailableException.class.getSuperclass() == Exception.class, "checked exception");
            Library l = lib();
            l.borrow("Zoe", "1");
            eq("Zoe", l.holderOf("1"));
            eq(null, l.holderOf("2"));
            fails(UnavailableException.class, () -> l.borrow("Ana", "1"));
            fails(IllegalArgumentException.class, () -> l.borrow("Bob", "2"));
            fails(IllegalArgumentException.class, () -> l.borrow("Ana", "9"));
        });
        test("waiting line is first come, first served", () -> {
            Library l = lib();
            l.borrow("Zoe", "1"); l.reserve("Leo", "1"); l.reserve("Ana", "1");
            l.giveBack("1"); eq("Leo", l.holderOf("1"));
            l.giveBack("1"); eq("Ana", l.holderOf("1"));
            l.giveBack("1"); eq(null, l.holderOf("1"));
        });
        test("loan counts and top member", () -> {
            Library l = lib();
            eq(null, l.topMember());
            l.borrow("Zoe", "1"); l.borrow("Ana", "2");
            eq(List.of("Ana", "Zoe"), new ArrayList<>(l.borrowCounts().keySet()));
            eq("Ana", l.topMember());
            l.giveBack("1"); l.borrow("Zoe", "1");
            eq("Zoe", l.topMember());
        });
        test("word frequency", () -> eq("{java=3, oop=2}",
            Words.count(new String[] {"Java", "oop", "java", "JAVA", "OOP"}).toString()));
        finish();
    }
}
