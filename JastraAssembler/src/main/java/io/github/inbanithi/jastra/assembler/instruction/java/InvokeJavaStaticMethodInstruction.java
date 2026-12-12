package io.github.inbanithi.jastra.assembler.instruction.java;

import io.github.inbanithi.jastra.specification.core.OpCode;
import io.github.inbanithi.jastra.specification.instruction.Instruction;

import java.io.DataOutputStream;
import java.io.IOException;

public class InvokeJavaStaticMethodInstruction extends Instruction {

    public InvokeJavaStaticMethodInstruction() {
        super(OpCode.Java.INVOKE_STATIC);
    }

    @Override
    public int getSize() {
        return 1;
    }

    @Override
    public void writeTo(DataOutputStream out) throws IOException {
        out.write(opCode);
    }
}
