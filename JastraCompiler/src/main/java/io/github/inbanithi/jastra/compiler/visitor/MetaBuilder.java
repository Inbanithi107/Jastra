package io.github.inbanithi.jastra.compiler.visitor;

import io.github.inabnithi.jastra.compiler.JastraBaseVisitor;
import io.github.inabnithi.jastra.compiler.JastraParser;
import io.github.inbanithi.jastra.compiler.core.Environment;
import io.github.inbanithi.jastra.compiler.core.Function;
import io.github.inbanithi.jastra.specification.core.Constant;
import io.github.inbanithi.jastra.specification.core.ConstantType;
import org.antlr.v4.runtime.tree.ParseTree;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class MetaBuilder extends JastraBaseVisitor<Object> {

    public Map<String, Function> functions = new HashMap<>();

    private int functionIndexer = 0;

    @Override
    public Object visitImportStatement(JastraParser.ImportStatementContext ctx) {
        String qualifiedName = ctx.Identifier().stream()
                .limit(ctx.AS() != null
                        ? ctx.Identifier().size() - 1
                        : ctx.Identifier().size())
                .map(ParseTree::getText)
                .collect(Collectors.joining("."));

        String referenceName =  ctx.Identifier(ctx.Identifier().size() - 1).getText();

        //System.out.println(referenceName);

        Environment.metaData.file.addConstant(new Constant(Environment.metaData.constTable.addConstant(referenceName), ConstantType.STRING, referenceName));

        return null;
    }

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
        functions.put(function.name, function);
        return null;
    }
}
