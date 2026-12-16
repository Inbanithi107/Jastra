package io.github.inbanithi.jastra.compiler.visitor;

import io.github.inabnithi.jastra.compiler.JastraBaseVisitor;
import io.github.inabnithi.jastra.compiler.JastraParser;
import io.github.inbanithi.jastra.compiler.core.Environment;
import io.github.inbanithi.jastra.specification.core.Value;

public class ExpressionVisitor extends JastraBaseVisitor<Object> {

    @Override
    public Object visitRelationalExpression(JastraParser.RelationalExpressionContext ctx) {
        visit(ctx.additiveExpression(0));
        for(int i=1;i<ctx.additiveExpression().size();i++){
            String operator = ctx.getChild(2*i-1).getText();
            visit(ctx.additiveExpression(i));
            switch (operator) {
                case "<" -> Environment.func.cmpLt();
                case ">" -> Environment.func.cmpGt();
                case "==" -> Environment.func.cmpEq();
                case "<=" -> Environment.func.cmpLeq();
                case ">=" -> Environment.func.cmpGeq();
                case "!=" -> Environment.func.cmpNeq();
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
                case "+" -> Environment.func.add();
                case "-" -> Environment.func.subtract();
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
                case "*" -> Environment.func.multiply();
                case "/" -> Environment.func.divide();
                case "%" -> System.out.println("mod");
                default -> throw new RuntimeException("Unknown operator: " + operator);
            };
        }
        return null;
    }

    @Override
    public Object visitPrimaryExpression(JastraParser.PrimaryExpressionContext ctx) {
        Value value = null;
        if (ctx.INTEGER_LITERAL() != null) {
            value = Value.ofInt(Integer.parseInt(ctx.getText()));
        }

        if (ctx.LONG_LITERAL() != null) {
            value = Value.ofLong(Long.parseLong(ctx.getText().replaceAll("[lL]$", "")));
        }

        if (ctx.FLOAT_LITERAL() != null) {
            value = Value.ofFloat(Float.parseFloat(ctx.getText().replaceAll("[fF]$", "")));
        }

        if (ctx.DOUBLE_LITERAL() != null) {
            value = Value.ofDouble(Double.parseDouble(ctx.getText().replaceAll("[dD]$", "")));
        }

        if (ctx.BOOLEAN_LITERAL() != null) {
            String val = ctx.getText();
            value = Value.ofBoolean(val.equals("true"));
        }

        if (ctx.CHAR_LITERAL() != null) {
            value = Value.ofChar(ctx.getText().charAt(1));
        }

        if (ctx.STRING_LITERAL() != null) {
            String val = ctx.getText();
            value = Value.ofString(val.substring(1, val.length()-1));
        }

        if (ctx.Identifier() != null) {
            Environment.func.load(Environment.currFunc.table.getVariable(ctx.Identifier().getText()));
            return null;
        }

        if (ctx.expression() != null) {
            visit(ctx.expression());
            return null;
        }

        Environment.func.push(value);

        return null;
    }
}
