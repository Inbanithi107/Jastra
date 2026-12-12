package io.github.inbanithi.jastra.assembler.instruction.java;

import io.github.inbanithi.jastra.specification.core.OpCode;
import io.github.inbanithi.jastra.specification.instruction.Instruction;

import java.io.DataOutputStream;
import java.io.IOException;

public class InvokeJavaMethodInstruction extends Instruction {

    public InvokeJavaMethodInstruction() {
        super(OpCode.Java.INVOKE);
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
