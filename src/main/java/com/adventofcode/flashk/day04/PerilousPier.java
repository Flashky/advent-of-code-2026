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
        return barcodes.stream().mapToLong(this::shortestPattern).sum();
    }

    public long solveB() {
        String barcode = String.join(StringUtils.EMPTY, barcodes);
        return shortestPattern(barcode);
        /*
        List<Character> characters = barcode.chars().mapToObj(c -> (char)c).toList();

        List<Character> instructions = new ArrayList<>();

        boolean found = false;
        int sectionSize = 1;

        while(!found) {
            // En lugar de esto, debería generar las posibles combinaciones de instruciones y verificar si alguna permite
            // coincidir con todas las secciones del barcode.
            instructions.add(barcode.charAt(sectionSize - 1));

            // Esto se seguiría haciendo UNA única vez por cada sectionSize
            List<List<Character>> sections = characters.stream()
                    .gather(Gatherers.windowFixed(sectionSize))
                    .toList();

            // Esta parte se haría una vez por cada posible combinación de instrucciones.
            // Únicamente hasta encontrar la primera combinación que funcione.
            boolean invalidPattern = false;
            for(List<Character> section : sections) {
                if(!sectionMatchesPattern(section, instructions)) {
                    sectionSize++;
                    invalidPattern = true;
                    break;
                }
            }

            found = !invalidPattern;

        }

        return sectionSize;*/
    }

    private boolean sectionMatchesPattern(List<Character> section, List<Character> pattern) {
        for(int i = 0; i < section.size(); i++) {
            char sectionChar = section.get(i);
            char patternChar = pattern.get(i);

            // It doesn't matter, any value of the pattern will be valid.
            if(sectionChar == UNKNOWN) {
                continue;
            }

            // What if the pattern is unknown? It could matter...
            if(patternChar == UNKNOWN) {
                continue;
            }

            if(sectionChar != patternChar) {
                return false;
            }
        }
        return true;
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
            return shortestPattern(barcode, instructions + barcode[barcodeIndex], barcodeIndex+1);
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
