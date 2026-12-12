package io.github.inbanithi.jastra.interop;

import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.file.Path;

public class JavaBridge {

    private final ClassResolver classResolver;

    private final DescriptorResolver  descriptorResolver;

    public JavaBridge(Path rootPath) {
        JastraClassLoader classLoader = new JastraClassLoader(ClassLoader.getSystemClassLoader());
        try {
            classLoader.addClassDirectory(rootPath);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        this.classResolver = new ClassResolver(classLoader);
        this.descriptorResolver = new DescriptorResolver(classResolver);
    }

    private Constructor<?> resolveConstructor(Class<?> clazz, String descriptor){
        try {
            Class<?>[] parameterTypes = descriptorResolver.resolveParameters(descriptor);
            return clazz.getDeclaredConstructor(parameterTypes);
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            throw new RuntimeException(e);
        }
    }

    public Object createInstance(String className, String descriptor, Object... args){
        Class<?> clazz = classResolver.resolve(className);
        try {
            return resolveConstructor(clazz, descriptor).newInstance(args);
        } catch (InstantiationException | IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    public Object invoke(Object instance, String methodName, String descriptor, Object... args){
        try {
            Method method = instance.getClass().getMethod(methodName, descriptorResolver.resolveParameters(descriptor));
            return method.invoke(instance, args);
        } catch (NoSuchMethodException | ClassNotFoundException | InvocationTargetException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    public Object invokeStatic(String className, String methodName, String descriptor, Object... args) {
        try {
            Class<?> clazz = classResolver.resolve(className);
            Method method = clazz.getMethod(methodName, descriptorResolver.resolveParameters(descriptor));
            return method.invoke(null, args);
        } catch (NoSuchMethodException | ClassNotFoundException | InvocationTargetException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    public Object getField(Object instance, String fieldName){
        try {
            Field field = instance.getClass().getField(fieldName);
            return field.get(instance);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    public Object getStaticField(String className, String fieldName){
        try {
            Class<?> clazz = classResolver.resolve(className);
            Field field = clazz.getField(fieldName);
            return field.get(null);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    public void setField(Object instance, String fieldName, Object value) {
        try {
            Field field = instance.getClass().getField(fieldName);
            field.set(instance, value);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    public void setStaticField(String className, String fieldName, Object value) {
        try {
            Class<?> clazz = classResolver.resolve(className);
            Field field = clazz.getField(fieldName);
            field.set(null, value);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }
}
