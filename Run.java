import java.nio.file.*;
import java.util.*;
import javax.tools.ToolProvider;

/** Checks your work. Usage: java Run.java 3   or   java Run.java all */
public class Run {
    public static void main(String[] args) throws Exception {
        if (args.length != 1) {
            System.out.println("Usage: java Run.java <1-10 | all>");
            System.exit(2);
        }
        boolean ok = true;
        if (args[0].equals("all")) {
            for (int i = 1; i <= 10; i++) ok &= run(i);
        } else {
            ok = run(Integer.parseInt(args[0]));
        }
        System.exit(ok ? 0 : 1);
    }

    static boolean run(int n) throws Exception {
        String id = String.format("%02d", n);
        System.out.println("\n=== Step " + id + " ===");
        Path out = Files.createTempDirectory("step" + id);
        List<String> javac = new ArrayList<>(List.of("-d", out.toString(), "-encoding", "UTF-8"));
        try (var files = Files.list(Path.of("src", "step" + id))) {
            files.map(Path::toString).filter(f -> f.endsWith(".java")).forEach(javac::add);
        }
        if (javac.size() == 4) {
            System.out.println("  TODO  no .java files yet in src/step" + id + " (read its README.md)");
            return false;
        }
        javac.add("tests/Check.java");
        javac.add("tests/Step" + id + "Test.java");
        var compiler = ToolProvider.getSystemJavaCompiler();
        if (compiler.run(null, null, null, javac.toArray(String[]::new)) != 0) {
            System.out.println("  FAIL  does not compile: compare your names and signatures with the README");
            return false;
        }
        String java = ProcessHandle.current().info().command().orElse("java");
        return new ProcessBuilder(java, "-cp", out.toString(), "Step" + id + "Test")
                .inheritIO().start().waitFor() == 0;
    }
}
