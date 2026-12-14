import java.util.*;

public class Step09Test extends Check {
    public static void main(String[] args) {
        test("generic class Pair<T>", () -> {
            eq(1, Pair.class.getTypeParameters().length);
            Pair<String> p = new Pair<>("Ana", "Leo");
            Pair<String> q = p.swapped();
            eq("Leo", q.getFirst()); eq("Ana", q.getSecond());
            eq("Ana", p.getFirst());
        });
        test("bounded type Stats<T extends Number>", () -> {
            yes(Stats.class.getTypeParameters()[0].getBounds()[0] == Number.class, "T extends Number");
            Stats<Integer> s = new Stats<>();
            s.add(2); s.add(3);
            eq(5.0, s.total());
        });
        test("generic methods", () -> {
            eq("Ana", Tools.first(List.of("Ana", "Leo")));
            eq(9, Tools.max(List.of(3, 9, 4)));
            eq("pear", Tools.max(List.of("kiwi", "pear", "apple")));
            fails(NoSuchElementException.class, () -> Tools.max(new ArrayList<String>()));
        });
        // These lines only COMPILE if your wildcards follow PECS.
        test("producer extends", () -> {
            List<Integer> ints = List.of(1, 2);
            List<Double> doubles = List.of(0.5, 1.5);
            eq(3.0, Tools.sum(ints));
            eq(2.0, Tools.sum(doubles));
        });
        test("consumer super", () -> {
            List<Number> numbers = new ArrayList<>();
            List<Object> objects = new ArrayList<>();
            Tools.fill(numbers, 3); Tools.fill(objects, 1);
            eq(List.of(1, 2, 3), numbers);
            eq(List.of(1), objects);
        });
        finish();
    }
}
