package io.github.inbanithi.jastra.compiler.core;

import io.github.inbanithi.jastra.assembler.function.FunctionBuilder;
import io.github.inbanithi.jastra.compiler.visitor.ExpressionVisitor;
import io.github.inbanithi.jastra.compiler.visitor.StatementVisitor;

public final class Environment {

    public static FunctionBuilder func;

    public static MetaData metaData = new MetaData();

    public static Function currFunc;

    public static final ExpressionVisitor expr = new ExpressionVisitor();

    public static final StatementVisitor stmt = new StatementVisitor();

}
