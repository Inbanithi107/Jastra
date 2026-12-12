package io.github.inbanithi.jastra.core;

import java.io.IOException;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Files;
import java.nio.file.Path;

public class JastraClassLoader extends URLClassLoader {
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
        addURL(path.toUri().toURL());
    }
}
