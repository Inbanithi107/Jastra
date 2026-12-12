package io.github.inbanithi.jastra.handler.java;

import io.github.inbanithi.jastra.core.JastraVirtualMachine;
import io.github.inbanithi.jastra.handler.Handler;
import io.github.inbanithi.jastra.specification.core.Type;
import io.github.inbanithi.jastra.specification.core.Value;
import io.github.inbanithi.jastra.specification.vm.Frame;

public class GetJavaFieldHandler extends Handler {
    @Override
    public void execute(JastraVirtualMachine vm, Frame frame) {
        String fieldName = frame.operandStack.pop().asString();
        Value value = frame.operandStack.pop();
        if(!value.type().equals(Type.JAVA_OBJECT)){
            throw new RuntimeException(value.type()+" is not a java object");
        }
        frame.operandStack.push(Value.ofJavaObject(vm.javaBridge.getField(value.raw(), fieldName)));
    }
}
