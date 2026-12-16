package io.github.inbanithi.jastra.compiler.core;

import io.github.inbanithi.jastra.assembler.file.JastraFile;
import io.github.inbanithi.jastra.assembler.function.FunctionBuilder;

import java.util.HashMap;
import java.util.Map;

public class MetaData {

    public Map<String, Function> functions;

    public JastraFile file;

    public ConstantTable constTable = new ConstantTable();

}
