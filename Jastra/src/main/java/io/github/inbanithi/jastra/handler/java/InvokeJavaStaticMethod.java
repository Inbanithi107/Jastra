package io.github.inbanithi.jastra.handler.java;

import io.github.inbanithi.jastra.core.JastraVirtualMachine;
import io.github.inbanithi.jastra.handler.Handler;
import io.github.inbanithi.jastra.specification.core.Value;
import io.github.inbanithi.jastra.specification.vm.Frame;

public class InvokeJavaStaticMethod extends Handler {
    @Override
    public void execute(JastraVirtualMachine vm, Frame frame) {
        int argCount = frame.operandStack.pop().asInt();
        Object[] args = new Object[argCount];
        int k = 4;
        for(int i=k;i<argCount+k;i++){
            args[i-k] = frame.registers[i].raw();
        }

        String descriptor = frame.registers[2].asString();
        String methodName = frame.registers[1].asString();
        String className = frame.registers[0].asString();
        Object value = vm.javaBridge.invokeStatic(className, methodName, descriptor, args);
        frame.operandStack.push(Value.ofJavaObject(value));
    }
}
