import java.util.*;

public class Step04Test extends Check {
    public static void main(String[] args) {
        test("enum constants, in order", () -> {
            eq(List.of(Category.NOVEL, Category.SCIENCE, Category.MAGAZINE), Arrays.asList(Category.values()));
            eq(Category.SCIENCE, Category.valueOf("SCIENCE"));
        });
        test("each constant has its own data", () -> {
            eq(21, Category.NOVEL.loanDays());
            eq(14, Category.SCIENCE.loanDays());
            eq(7, Category.MAGAZINE.loanDays());
            privateFields(Category.class);
        });
        test("varargs accepts 0..n arguments", () -> {
            yes(Loans.class.getDeclaredMethod("totalDays", Category[].class).isVarArgs(), "use Category...");
            eq(0, Loans.totalDays());
            eq(35, Loans.totalDays(Category.NOVEL, Category.MAGAZINE, Category.MAGAZINE));
        });
        finish();
    }
}
