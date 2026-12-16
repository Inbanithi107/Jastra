package io.github.inbanithi.jastra.compiler.visitor;

import io.github.inabnithi.jastra.compiler.JastraBaseVisitor;
import io.github.inabnithi.jastra.compiler.JastraParser;
import io.github.inbanithi.jastra.compiler.core.Environment;
import io.github.inbanithi.jastra.specification.function.JastraFunction;

public class StatementVisitor extends JastraBaseVisitor<Object> {

    @Override
    public Object visitVariableDeclrationStatement(JastraParser.VariableDeclrationStatementContext ctx) {
        String name = ctx.Identifier().getText();
        //System.out.println(name);
        Environment.expr.visit(ctx.expression());
        Environment.func.popAndStore(Environment.currFunc.table.addVariable(name));
        return null;
    }

    @Override
    public Object visitAssignmentStatement(JastraParser.AssignmentStatementContext ctx) {
        String name = ctx.Identifier().getText();
        Environment.expr.visit(ctx.expression());
        Environment.func.popAndStore(Environment.currFunc.table.addVariable(name));
        return null;
    }

    @Override
    public Object visitBlock(JastraParser.BlockContext ctx) {
        for(var stmt : ctx.statement()){
            Environment.stmt.visit(stmt);
        }
        return null;
    }

    @Override
    public Object visitReturnStatement(JastraParser.ReturnStatementContext ctx) {
        JastraFunction function = null;
        int size = ctx.Identifier().size();
        if(size>0){
            function = Environment.func.returnValues(size);
        }else {
            function = Environment.func.returnVoid();
        }
        Environment.metaData.file.addFunction(function);
        Environment.func = null;
        Environment.currFunc = null;
        return null;
    }
}
