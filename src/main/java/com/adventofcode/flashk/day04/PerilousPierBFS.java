package com.adventofcode.flashk.day04;

import static java.lang.IO.println;

import module java.base;
import org.apache.commons.lang3.StringUtils;

public class PerilousPierBFS {

    private static final char RED = 'r';
    private static final char ORANGE = 'o';
    private static final char YELLOW = 'y';
    private static final char GREEN = 'g';
    private static final char BLUE = 'b';
    private static final char VIOLET = 'v';
    private static final char UNKNOWN = '?';
    private final char[] pattern = {RED, ORANGE, YELLOW, GREEN, BLUE, VIOLET};

    private final List<String> barcodes;

    public PerilousPierBFS(List<String> input) {
        this.barcodes = input;
    }

    public long solveA() {
        return barcodes.stream().mapToLong(this::shortestPattern).sum();
    }

    public long solveB() {
        String barcode = String.join(StringUtils.EMPTY, barcodes);
        return shortestPattern(barcode);
    }

    private long shortestPattern(String barcode) {

        if(StringUtils.countMatches(barcode, String.valueOf(UNKNOWN)) == barcode.length()) {
            return 1;
        }

        Queue<String> printPatterns = initializeQueue(barcode);
        char[] barcodeChars = barcode.toCharArray();

        int sectionSize = 0;
        while(!printPatterns.isEmpty() && sectionSize < 1) {
            String printPattern = printPatterns.poll();
            if(canPrint(printPattern, barcodeChars)) {
                sectionSize = printPattern.length();
            }
            printPatterns.addAll(nextPatterns(printPattern, barcodeChars));
        }

        return sectionSize;
    }

    private Queue<String> nextPatterns(String printPattern, char[] barcodeChars) {

        if(printPattern.length() == barcodeChars.length) {
            return new ArrayDeque<>();
        }

        Queue<String> nextPatterns = new ArrayDeque<>();

        int barcodeIndex = printPattern.length();

        if(barcodeChars[barcodeIndex] == UNKNOWN) {
            for(char color : pattern) {
                nextPatterns.add(printPattern + color);
            }
        } else {
            nextPatterns.add(printPattern + barcodeChars[barcodeIndex]);
        }

        return nextPatterns;
    }

    private Queue<String> initializeQueue(String barcode) {
        Queue<String> printPatterns = new ArrayDeque<>();

        if(barcode.startsWith("?")) {
            for(char color : pattern) {
                printPatterns.add(String.valueOf(color));
            }
        } else {
            printPatterns.add(barcode.substring(0,1));
        }

        return printPatterns;
    }


    private boolean canPrint(String printPattern, char[] barcode) {

        int repetitions = (int) Math.ceil((double) barcode.length / printPattern.length());
        String completePattern = printPattern.repeat(repetitions);

        char[] completePatternChars = completePattern.toCharArray();
        boolean canPrint = true;
        for(int i = 0; i < barcode.length; i++) {
            if((barcode[i] != UNKNOWN) && (barcode[i] != completePatternChars[i])) {
                return false;
            }
        }

        return canPrint;
    }

}

