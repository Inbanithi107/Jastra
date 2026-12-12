package io.github.inbanithi.jastra.interop;

import org.objectweb.asm.Type;

public class DescriptorResolver {

    private final ClassResolver classResolver;

    public DescriptorResolver(ClassResolver classResolver) {
        this.classResolver = classResolver;
    }

    public Class<?> resolveType(String descriptor)
            throws ClassNotFoundException {

        Type type = Type.getType(descriptor);

        return resolve(type);
    }

    public Class<?>[] resolveParameters(String descriptor)
            throws ClassNotFoundException {

        Type[] argumentTypes =
                Type.getArgumentTypes(descriptor);

        Class<?>[] parameters =
                new Class<?>[argumentTypes.length];

        for (int i = 0; i < argumentTypes.length; i++) {
            parameters[i] = resolve(argumentTypes[i]);
        }

        return parameters;
    }

    public Class<?> resolveReturnType(String descriptor)
            throws ClassNotFoundException {

        Type returnType =
                Type.getReturnType(descriptor);

        return resolve(returnType);
    }

    private Class<?> resolve(Type type)
            throws ClassNotFoundException {

        return switch (type.getSort()) {

            case Type.VOID -> void.class;
            case Type.BOOLEAN -> boolean.class;
            case Type.CHAR -> char.class;
            case Type.BYTE -> byte.class;
            case Type.SHORT -> short.class;
            case Type.INT -> int.class;
            case Type.FLOAT -> float.class;
            case Type.LONG -> long.class;
            case Type.DOUBLE -> double.class;

            case Type.ARRAY -> {
                Class<?> component =
                        resolve(type.getElementType());

                yield java.lang.reflect.Array
                        .newInstance(component, 0)
                        .getClass();
            }

            case Type.OBJECT ->
                    classResolver.resolve(type.getClassName());

            default -> throw new IllegalArgumentException(
                    "Unsupported JVM descriptor: " +
                            type.getDescriptor()
            );
        };
    }

}
