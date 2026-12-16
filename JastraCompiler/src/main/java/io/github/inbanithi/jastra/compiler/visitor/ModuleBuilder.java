package io.github.inbanithi.jastra.compiler.visitor;

import io.github.inabnithi.jastra.compiler.JastraBaseVisitor;
import io.github.inabnithi.jastra.compiler.JastraParser;
import io.github.inbanithi.jastra.assembler.function.FunctionBuilder;
import io.github.inbanithi.jastra.compiler.core.Environment;
import io.github.inbanithi.jastra.compiler.core.Function;

public class ModuleBuilder extends JastraBaseVisitor<Object> {

    @Override
    public Object visitFunctionDeclrationStatement(JastraParser.FunctionDeclrationStatementContext ctx) {

        Environment.func = new FunctionBuilder();
        String name = ctx.Identifier().getText();
        Function function = Environment.metaData.functions.get(name);
        Environment.currFunc = function;
        Environment.func.id(function.id).name(name).argCount(function.argCount);
        Environment.stmt.visit(ctx.block());
        return null;
    }
}
