package io.github.inbanithi.jastra.compiler.visitor;

import io.github.inabnithi.jastra.compiler.JastraBaseVisitor;
import io.github.inabnithi.jastra.compiler.JastraParser;
import io.github.inbanithi.jastra.assembler.file.JastraFile;
import io.github.inbanithi.jastra.assembler.function.FunctionBuilder;
import io.github.inbanithi.jastra.specification.core.Constant;
import io.github.inbanithi.jastra.specification.core.ConstantType;
import io.github.inbanithi.jastra.specification.core.Value;
import io.github.inbanithi.jastra.specification.function.JastraFunction;

import java.util.HashMap;
import java.util.Map;

public class ModuleBuilder extends JastraBaseVisitor<Object> {

    private JastraFile file;

    private FunctionBuilder func;

    private Map<String,Integer> functions;

    private Map<String, Integer> constants = new HashMap<>();

    private int constantIndexer;

    public ModuleBuilder(String name, Map<String,Integer> map) {
        file = new JastraFile(name);
        functions = map;
    }

    public JastraFile getFile(){
        return file;
    }

    @Override
    public Object visitRelationalExpression(JastraParser.RelationalExpressionContext ctx) {
        visit(ctx.additiveExpression(0));
        for(int i=1;i<ctx.additiveExpression().size();i++){
            String operator = ctx.getChild(2*i-1).getText();
            visit(ctx.additiveExpression(i));
            switch (operator) {
                case "<" -> System.out.println("cmp_lt");
                case ">" -> System.out.println("cmp_gt");
                case "==" -> System.out.println("cmp_eq");
                default -> throw new RuntimeException("Unknown operator: " + operator);
            };
        }
        return null;
    }

    @Override
    public Object visitAdditiveExpression(JastraParser.AdditiveExpressionContext ctx) {
        visit(ctx.multiplicativeExpression(0));
        for(int i=1;i<ctx.multiplicativeExpression().size();i++){
            String operator = ctx.getChild(2*i-1).getText();
            visit(ctx.multiplicativeExpression(i));
            switch (operator) {
                case "+" -> System.out.println("add");
                case "-" -> System.out.println("sub");
                default -> throw new RuntimeException("Unknown operator: " + operator);
            };
        }
        return null;
    }

    @Override
    public Object visitMultiplicativeExpression(JastraParser.MultiplicativeExpressionContext ctx) {
        visit(ctx.primaryExpression(0));
        for(int i=1;i<ctx.primaryExpression().size();i++){
            String operator = ctx.getChild(2*i-1).getText();
            visit(ctx.primaryExpression(i));
            switch (operator) {
                case "*" -> System.out.println("mul");
                case "/" -> System.out.println("divide");
                case "%" -> System.out.println("mod");
                default -> throw new RuntimeException("Unknown operator: " + operator);
            };
        }
        return null;
    }

    @Override
    public Object visitPrimaryExpression(JastraParser.PrimaryExpressionContext ctx) {
        if (ctx.Number()!=null){
            System.out.println("push "+ctx.Number().getText());
        }
        else if (ctx.Identifier()!=null){
            System.out.println("load "+ctx.Identifier().getText());
        }
        else {
            visit(ctx.expression());
        }

        return null;
    }
}
