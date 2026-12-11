package com.adventofcode.flashk.day11;

import static java.lang.IO.println;

import module java.base;

public class SprawlingWarehouse {

    private final List<Instruction> instructions;

    public SprawlingWarehouse(List<String> inputs) {
        instructions = inputs.stream().map(Instruction::new).toList();
    }

    public long solveA() {
        long acc = 2026;
        for(Instruction instruction : instructions) {
            acc = instruction.execute(acc);
        }
        return acc;
    }

    public long solveB() {
        return 0L;
    }

    public long debugSamplePart2(long locationId) {
        long acc = locationId;
        for(Instruction instruction : instructions) {
            acc = instruction.execute(acc);
        }
        return acc;
    }



}
