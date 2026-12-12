package io.github.inbanithi.jastra.interop;

import java.io.IOException;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Set;

public class JastraClassLoader extends URLClassLoader {

    private final Set<Path> loadedJars = new HashSet<>();
    private final Set<Path> loadedDirectories = new HashSet<>();

    public JastraClassLoader(ClassLoader parent) {
        super(new URL[0], parent);
    }

    public synchronized void addJar(Path jar) throws IOException {

        Path path = jar.toRealPath();

        if (!Files.isRegularFile(path)) {
            throw new IllegalArgumentException(
                    "Not a valid JAR file: " + path
            );
        }

        if (!path.toString().endsWith(".jar")) {
            throw new IllegalArgumentException(
                    "Expected a JAR file: " + path
            );
        }

        if (loadedJars.add(path)) {
            addURL(path.toUri().toURL());
        }
    }

    public synchronized void addClassDirectory(Path directory)
            throws IOException {

        Path path = directory.toRealPath();

        if (!Files.isDirectory(path)) {
            throw new IllegalArgumentException(
                    "Not a valid class directory: " + path
            );
        }

        if (loadedDirectories.add(path)) {
            addURL(path.toUri().toURL());
        }
    }

    public Class<?> load(String className)
            throws ClassNotFoundException {

        return loadClass(className);
    }
}
