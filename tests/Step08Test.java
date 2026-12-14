import java.util.List;

public class Step08Test extends Check {
    public static void main(String[] args) {
        test("leaf and composite share one interface", () -> {
            yes(Node.class.isInterface(), "Node must be an interface");
            Node d = new Document("cv", 2), f = new Folder("root");
            eq("cv", d.name()); eq(2, d.pages());
            eq("root", f.name()); eq(0, f.pages());
        });
        test("pages() recurses through the tree", () -> {
            Folder root = new Folder("root"), sub = new Folder("sub"), deep = new Folder("deep");
            deep.add(new Document("c", 5));
            sub.add(new Document("b", 3)); sub.add(deep);
            root.add(new Document("a", 1)); root.add(sub);
            eq(9, root.pages());
        });
        test("clone() makes a deep copy", () -> {
            ReadingList a = new ReadingList();
            a.add("Dune");
            ReadingList b = a.clone();
            b.add("Emma");
            eq(List.of("Dune"), a.titles());
            eq(List.of("Dune", "Emma"), b.titles());
        });
        finish();
    }
}
