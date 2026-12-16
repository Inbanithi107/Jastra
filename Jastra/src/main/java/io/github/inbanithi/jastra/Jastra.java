package io.github.inbanithi.jastra;

import io.github.inbanithi.jastra.core.JastraVirtualMachine;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;

public class Jastra {

    public static void main(String[] args) throws IOException {
        String filename = args[0];
        JastraVirtualMachine jvm = new JastraVirtualMachine(filename);
        System.out.println(Arrays.toString(Files.readAllBytes(Paths.get(filename + ".jc"))));
        jvm.execute(null);
    }

}
