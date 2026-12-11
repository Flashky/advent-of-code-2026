package com.adventofcode.flashk.day11;

import static java.lang.IO.println;

import module java.base;

public class SprawlingWarehouse {

    private final List<Instruction> instructions;

    public SprawlingWarehouse(List<String> inputs) {
        instructions = inputs.stream().map(Instruction::new).toList();
    }

    public long solveA(long initialValue) {
        long acc = initialValue;
        for(Instruction instruction : instructions) {
            acc = instruction.execute(acc);
        }
        return acc;
    }

    public long solveB() {

        long result = 0L;
        for(int i = Integer.MIN_VALUE; i < Integer.MAX_VALUE; i++) {
            long instructionsResult = solveA(i);
            if(instructionsResult == 2026) {
                result++;
            }

        }

        // Solve last case separately
        long instructionsResult = solveA(Integer.MAX_VALUE);
        if(instructionsResult == 2026) {
            result++;
        }

        return result;
    }



}
