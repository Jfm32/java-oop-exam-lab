import java.io.*;

public class Step07Test extends Check {
    static class Spy extends StringReader {
        boolean closed;
        Spy(String s) { super(s); }
        @Override public void close() { closed = true; super.close(); }
    }
    static class Broken extends Reader {
        boolean closed;
        @Override public int read(char[] c, int o, int l) throws IOException { throw new IOException("disk"); }
        @Override public void close() { closed = true; }
    }
    public static void main(String[] args) {
        test("custom exception is checked", () ->
            yes(NotEnoughCreditException.class.getSuperclass() == Exception.class, "extend Exception"));
        test("withdraw() validates before changing state", () -> {
            Account a = new Account(100);
            a.withdraw(30);
            eq(70, a.getBalance());
            fails(NotEnoughCreditException.class, () -> a.withdraw(500));
            fails(IllegalArgumentException.class, () -> a.withdraw(0));
            eq(70, a.getBalance());
        });
        test("catch and finally", () -> {
            Account a = new Account(100);
            int before = Atm.attempts();
            eq("OK", Atm.withdraw(a, 40));
            eq("REFUSED: balance is 60", Atm.withdraw(a, 61));
            eq("INVALID", Atm.withdraw(a, -1));
            eq(before + 3, Atm.attempts());
        });
        test("try-with-resources closes the reader", () -> {
            Spy ok = new Spy("first\nsecond"), empty = new Spy("");
            eq("first", Lines.firstLine(ok));
            eq("", Lines.firstLine(empty));
            Broken bad = new Broken();
            eq("ERROR", Lines.firstLine(bad));
            yes(ok.closed && empty.closed && bad.closed, "every reader must be closed");
        });
        finish();
    }
}
