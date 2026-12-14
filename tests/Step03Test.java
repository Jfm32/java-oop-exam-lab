import java.lang.reflect.Modifier;
import java.util.*;

public class Step03Test extends Check {
    public static void main(String[] args) {
        test("final class, private final field", () -> {
            yes(Modifier.isFinal(Isbn.class.getModifiers()), "Isbn must be final");
            privateFields(Isbn.class);
            yes(Modifier.isFinal(Isbn.class.getDeclaredField("code").getModifiers()), "code must be final");
        });
        test("equals() compares values", () -> {
            Object a = new Isbn("978"), b = new Isbn("978");
            yes(a.equals(a) && a.equals(b) && b.equals(a), "same code must be equal");
            yes(!a.equals(new Isbn("111")), "different codes are not equal");
            yes(!a.equals(null) && !a.equals("978"), "null and other types are not equal");
        });
        test("hashCode() agrees with equals()", () -> {
            eq(new Isbn("978").hashCode(), new Isbn("978").hashCode());
            Set<Isbn> set = new HashSet<>();
            set.add(new Isbn("978")); set.add(new Isbn("978"));
            eq(1, set.size());
        });
        test("toString()", () -> eq("ISBN 978", new Isbn("978").toString()));
        finish();
    }
}
