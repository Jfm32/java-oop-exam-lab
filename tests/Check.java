import java.lang.reflect.*;
import java.util.Objects;

/** A tiny test helper, so the project needs nothing but a JDK. */
public class Check {
    public interface Body { void run() throws Throwable; }
    private static int failed;

    static void test(String name, Body body) {
        try {
            body.run();
            System.out.println("  PASS  " + name);
        } catch (Throwable t) {
            failed++;
            System.out.println("  FAIL  " + name + "\n        " + t);
        }
    }
    static void eq(Object expected, Object actual) {
        if (!Objects.equals(expected, actual))
            throw new AssertionError("expected <" + expected + "> but got <" + actual + ">");
    }
    static void yes(boolean ok, String why) {
        if (!ok) throw new AssertionError(why);
    }
    static void fails(Class<? extends Throwable> type, Body body) throws Throwable {
        try {
            body.run();
        } catch (Throwable t) {
            if (type.isInstance(t)) return;
            throw t;
        }
        throw new AssertionError("expected " + type.getSimpleName() + " to be thrown");
    }
    static void privateFields(Class<?> c) {
        for (Field f : c.getDeclaredFields())
            yes(f.isSynthetic() || f.isEnumConstant() || Modifier.isPrivate(f.getModifiers()),
                c.getSimpleName() + "." + f.getName() + " must be private");
    }
    static void finish() {
        System.out.println(failed == 0 ? "  All checks passed." : "  " + failed + " check(s) failed.");
        System.exit(failed == 0 ? 0 : 1);
    }
}
