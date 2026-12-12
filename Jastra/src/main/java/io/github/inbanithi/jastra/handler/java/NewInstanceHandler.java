package io.github.inbanithi.jastra.handler.java;

import io.github.inbanithi.jastra.core.JastraVirtualMachine;
import io.github.inbanithi.jastra.handler.Handler;
import io.github.inbanithi.jastra.specification.core.Value;
import io.github.inbanithi.jastra.specification.vm.Frame;

public class NewInstanceHandler extends Handler {
    @Override
    public void execute(JastraVirtualMachine vm, Frame frame) {
        int argCount = frame.operandStack.pop().asInt();
        Object[] args = new Object[argCount];

        for(int i=3;i<argCount+3;i++){
            args[i-3] = frame.registers[i].raw();
        }

        String description = frame.registers[1].asString();
        String className = frame.registers[0].asString();

        Object value = vm.javaBridge.createInstance(className, description, args);
        frame.operandStack.push(Value.ofJavaObject(value));
    }
}
