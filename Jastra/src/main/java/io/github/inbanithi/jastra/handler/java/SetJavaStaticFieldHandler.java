package io.github.inbanithi.jastra.handler.java;

import io.github.inbanithi.jastra.core.JastraVirtualMachine;
import io.github.inbanithi.jastra.handler.Handler;
import io.github.inbanithi.jastra.specification.core.Value;
import io.github.inbanithi.jastra.specification.vm.Frame;

public class SetJavaStaticFieldHandler extends Handler {
    @Override
    public void execute(JastraVirtualMachine vm, Frame frame) {
        Value value = frame.operandStack.pop();
        String fieldName = frame.operandStack.pop().asString();
        String className = frame.operandStack.pop().asString();
        vm.javaBridge.setStaticField(className, fieldName, value);
    }
}
