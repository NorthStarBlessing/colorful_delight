package net.neoforged.devlaunch;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * Minimal, source-compatible re-implementation of NeoForged's DevLaunch launcher.
 *
 * <p>ModDevGradle launches every Gradle run with main class {@code net.neoforged.devlaunch.Main} and
 * passes the real main class + program arguments via an argument file (referenced as {@code @file},
 * whose format is one argument per line with {@code #} comments). DevLaunch's job is to run the
 * named main class in the same JVM (this is why ModDevGradle adds
 * {@code --add-exports cpw.mods.bootstraplauncher/cpw.mods.bootstraplauncher=ALL-UNNAMED}).</p>
 *
 * <p>The upstream artifact is not published to Maven Central and maven.neoforged.net is unreachable
 * in this build sandbox, so this equivalent implementation is vendored into the project-local Maven
 * repository (libs/localmaven) and bound exclusively for the {@code net.neoforged:DevLaunch}
 * module.</p>
 */
public final class Main {

    private Main() {
    }

    public static void main(String[] args) throws Throwable {
        List<String> flat = new ArrayList<>();
        for (String arg : args) {
            if (arg.startsWith("@") && arg.length() > 1) {
                for (String line : Files.readAllLines(Paths.get(arg.substring(1)), StandardCharsets.UTF_8)) {
                    String trimmed = line.trim();
                    if (!trimmed.isEmpty() && !trimmed.startsWith("#")) {
                        flat.add(trimmed);
                    }
                }
            } else {
                flat.add(arg);
            }
        }
        if (flat.isEmpty()) {
            throw new IllegalArgumentException("DevLaunch: no main class specified");
        }

        String mainClass = flat.get(0);
        String[] programArgs = flat.subList(1, flat.size()).toArray(new String[0]);

        Thread.currentThread().setContextClassLoader(ClassLoader.getSystemClassLoader());
        Method main = Class.forName(mainClass, true, ClassLoader.getSystemClassLoader())
                .getMethod("main", String[].class);
        try {
            main.invoke(null, (Object) programArgs);
        } catch (InvocationTargetException e) {
            Throwable cause = e.getCause();
            throw cause != null ? cause : e;
        }
    }
}
