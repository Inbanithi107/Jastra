package io.github.inbanithi.jastra.compiler.core;

import java.util.HashMap;

public class ConstantTable extends HashMap<String, Integer> {

    private int indexer=0;

    public int addConstant(String name){
        put(name, indexer++);
        return indexer-1;
    }

    public int getConstant(String name){
        return get(name);
    }

}
