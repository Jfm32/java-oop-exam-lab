import java.lang.reflect.Modifier;
import java.util.*;

public class Step02Test extends Check {
    public static void main(String[] args) {
        test("abstract superclass, two subclasses, private fields", () -> {
            yes(Modifier.isAbstract(Person.class.getModifiers()), "Person must be abstract");
            yes(Student.class.getSuperclass() == Person.class, "Student must extend Person");
            yes(Teacher.class.getSuperclass() == Person.class, "Teacher must extend Person");
            privateFields(Person.class); privateFields(Student.class); privateFields(Teacher.class);
        });
        test("dynamic binding and instanceof", () -> {
            Person[] people = { new Student("Ana", "CS"), new Teacher("Leo", "Math") };
            eq(List.of("Ana, student in CS", "Leo, teacher of Math"),
               Arrays.asList(Campus.describeAll(people)));
            eq(1, Campus.countStudents(people));
            eq("Ana", people[0].getName());
        });
        test("overloading is chosen at compile time", () -> {
            Student s = new Student("Ana", "CS");
            Person p = s;
            eq("STUDENT CS", Campus.badge(s));
            eq("VISITOR", Campus.badge(p));
        });
        finish();
    }
}
