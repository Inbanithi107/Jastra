package io.github.inbanithi.jastra.interop;

public class ClassResolver {

    private final ClassLoader classLoader;

    public ClassResolver(ClassLoader classLoader) {
        this.classLoader = classLoader;
    }

    public Class<?> resolve(String name){
        try {
            return Class.forName(name, false, classLoader);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
