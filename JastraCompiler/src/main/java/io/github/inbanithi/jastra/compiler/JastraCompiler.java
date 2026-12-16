package io.github.inbanithi.jastra.compiler;

import io.github.inabnithi.jastra.compiler.JastraLexer;
import io.github.inabnithi.jastra.compiler.JastraParser;
import io.github.inbanithi.jastra.assembler.file.JastraFile;
import io.github.inbanithi.jastra.assembler.writer.Assembler;
import io.github.inbanithi.jastra.compiler.core.Environment;
import io.github.inbanithi.jastra.compiler.visitor.MetaBuilder;
import io.github.inbanithi.jastra.compiler.visitor.ExpressionVisitor;
import io.github.inbanithi.jastra.compiler.visitor.ModuleBuilder;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class JastraCompiler {

    /*public static void main(String[] args) {
        String filename = args[0];
        try (FileReader reader = new FileReader(Paths.get(filename).toFile())) {
            String source = reader.readAllAsString();
            CharStream input = CharStreams.fromString(source);
            JastraLexer lexer = new JastraLexer(input);
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            JastraParser parser = new JastraParser(tokens);
            ParseTree tree = parser.program();
            MetaBuilder meta = new MetaBuilder();
            meta.visit(tree);
            ModuleBuilder builder = new ModuleBuilder(filename.substring(0, filename.lastIndexOf(".")), meta.functions);
            builder.visit(tree);
            JastraFile file = builder.getFile();
            Assembler assembler = new Assembler();
            assembler.assemble(file);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }*/

    public static void main(String[] args) throws IOException {
        String filename = args[0];
        String source = Files.readString(Paths.get(filename));
        CharStream input = CharStreams.fromString(source);
        JastraLexer lexer = new JastraLexer(input);
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        JastraParser parser = new JastraParser(tokens);
        ParseTree tree = parser.program();
        Environment.metaData.file = new JastraFile(filename.substring(0, filename.lastIndexOf(".")));
        MetaBuilder meta = new MetaBuilder();
        meta.visit(tree);
        Environment.metaData.functions = meta.functions;
        ModuleBuilder builder = new ModuleBuilder();
        builder.visit(tree);
        Assembler assembler = new Assembler();
        assembler.assemble(Environment.metaData.file);
    }

}
