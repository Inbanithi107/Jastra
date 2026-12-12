package io.github.inbanithi.jastra.handler.java;

import io.github.inbanithi.jastra.core.JastraVirtualMachine;
import io.github.inbanithi.jastra.handler.Handler;
import io.github.inbanithi.jastra.specification.core.Type;
import io.github.inbanithi.jastra.specification.core.Value;
import io.github.inbanithi.jastra.specification.vm.Frame;

public class InvokeMethodHandler extends Handler {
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

        Value instance = frame.registers[0];
        if(!instance.type().equals(Type.JAVA_OBJECT)){
            throw new RuntimeException(instance.type()+" is not a java object");
        }
        Object value = vm.javaBridge.invoke(instance.raw(), methodName, descriptor, args);
        frame.operandStack.push(Value.ofJavaObject(value));
    }
}
