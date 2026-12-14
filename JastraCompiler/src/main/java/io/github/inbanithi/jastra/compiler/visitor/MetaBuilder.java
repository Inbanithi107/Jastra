package io.github.inbanithi.jastra.compiler.visitor;

import io.github.inabnithi.jastra.compiler.JastraBaseVisitor;
import io.github.inabnithi.jastra.compiler.JastraParser;
import io.github.inbanithi.jastra.compiler.core.Function;

import java.util.HashMap;
import java.util.Map;

public class MetaBuilder extends JastraBaseVisitor<Object> {

    public Map<String, Function> functions = new HashMap<>();

    private int functionIndexer = 0;

    @Override
    public Object visitFunctionDeclrationStatement(JastraParser.FunctionDeclrationStatementContext ctx) {
        Function function = new Function();
        function.id = functionIndexer++;
        function.name = ctx.Identifier().getText();
        if(ctx.parameterList()!=null){
            function.argCount = ctx.parameterList().parameter().size();
            for(var parameter : ctx.parameterList().parameter()){
                String name = parameter.Identifier().getText();
                function.table.addVariable(name);
            }
        }else {
            function.argCount = 0;
        }
        System.out.println(function.argCount);
        return null;
    }
}
