package io.github.inbanithi.jastra.assembler.instruction.java;

import io.github.inbanithi.jastra.specification.core.OpCode;
import io.github.inbanithi.jastra.specification.instruction.Instruction;

import java.io.DataOutputStream;
import java.io.IOException;

public class GetJavaStaticFieldInstruction extends Instruction {


    public GetJavaStaticFieldInstruction() {
        super(OpCode.Java.GET_STATIC_FIELD);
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
