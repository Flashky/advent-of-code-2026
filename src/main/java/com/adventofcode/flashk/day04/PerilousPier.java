package com.adventofcode.flashk.day04;

import static java.lang.IO.println;

import module java.base;
import org.apache.commons.lang3.StringUtils;

public class PerilousPier {

    private static final char RED = 'r';
    private static final char ORANGE = 'o';
    private static final char YELLOW = 'y';
    private static final char GREEN = 'g';
    private static final char BLUE = 'b';
    private static final char VIOLET = 'v';
    private static final char UNKNOWN = '?';
    private final char[] pattern = {RED, ORANGE, YELLOW, GREEN, BLUE, VIOLET};

    private final List<String> barcodes;

    public PerilousPier(List<String> input) {
        this.barcodes = input;
    }

    public long solveA() {
        return barcodes.stream().map(this::shortestPattern).reduce(0L, Long::sum);
    }

    public long solveB() {
        String barcode = String.join(StringUtils.EMPTY, barcodes);
        return shortestPattern(barcode);
    }

    private long shortestPattern(String barcode) {
        return shortestPattern(barcode.toCharArray(), StringUtils.EMPTY, 0);
    }

    private long shortestPattern(final char[] barcode, String instructions, int barcodeIndex) {

        if(canPrint(barcode, instructions.toCharArray())) {
            return instructions.length();
        }

        if(barcodeIndex >= barcode.length) {
            return Long.MAX_VALUE;
        }

        long result = Long.MAX_VALUE;
        if(barcode[barcodeIndex] != UNKNOWN) {
            return Math.min(result, shortestPattern(barcode, instructions + barcode[barcodeIndex], barcodeIndex+1));
        } else {
            for(char instruction : pattern) {
                result = Math.min(result, shortestPattern(barcode, instructions + instruction, barcodeIndex + 1));
            }
            return result;
        }

    }

    private boolean canPrint(char[] barcode, char[] instructions) {

        if(instructions.length == 0) {
            return false;
        }

        int instructionIndex = 0;
        for(char barcodeCharacter : barcode) {
            char nextInstruction = instructions[instructionIndex % instructions.length];
            if(barcodeCharacter == UNKNOWN || barcodeCharacter == nextInstruction) {
                instructionIndex++;
            } else {
                return false;
            }
        }
        return true;
    }
}
