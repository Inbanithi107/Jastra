package io.github.inbanithi.jastra.handler.java;

import io.github.inbanithi.jastra.core.JastraVirtualMachine;
import io.github.inbanithi.jastra.handler.Handler;
import io.github.inbanithi.jastra.specification.core.Type;
import io.github.inbanithi.jastra.specification.core.Value;
import io.github.inbanithi.jastra.specification.vm.Frame;

public class SetJavaFieldHandler extends Handler {
    @Override
    public void execute(JastraVirtualMachine vm, Frame frame) {
        Value value = frame.operandStack.pop();
        String fieldName = frame.operandStack.pop().asString();
        Value instance = frame.operandStack.pop();
        if(!instance.type().equals(Type.JAVA_OBJECT)){
            throw new RuntimeException("cannot set java field, as the instance is not java object "+instance.type());
        }
        vm.javaBridge.setField(instance, fieldName, value);
    }
}
