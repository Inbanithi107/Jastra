package io.github.inbanithi.jastra.compiler.core;

import java.util.HashMap;

public class SymbolTable extends HashMap<String, Integer> {

    private int indexer = 0;

    public int addVariable(String name){
        if(containsKey(name)) {
            int index = get(name);
            put(name, index);
            return index;
        }
        put(name, indexer++);
        return indexer-1;
    }

    public int getVariable(String name) {
        return get(name);
    }

}
