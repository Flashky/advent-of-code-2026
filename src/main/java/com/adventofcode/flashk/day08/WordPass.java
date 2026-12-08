package com.adventofcode.flashk.day08;

import static java.lang.IO.println;

import module java.base;
import org.apache.commons.lang3.StringUtils;

public class WordPass {

    private static final Pattern NUMBER_PATTERN = Pattern.compile("(\\d+)");

    private final String seed;
    private final int passwordStart;
    private final int passwordLength;

    public WordPass(List<String> inputs) {

        this.seed = inputs.getFirst().split(" ")[1];

        Matcher matcher = NUMBER_PATTERN.matcher(inputs.get(1));
        matcher.find();
        this.passwordStart = Integer.parseInt(matcher.group(1));

        matcher = NUMBER_PATTERN.matcher(inputs.getLast());
        matcher.find();
        this.passwordLength = Integer.parseInt(matcher.group(1));

    }

    public String solveA() {
        StringBuilder extendedSeed = new StringBuilder(seed);
        int minimumLength = passwordStart + passwordLength;

        // Extension algorithm
        int step = 1;
        while(extendedSeed.length() < minimumLength) {
            int copyStartIndex = step - 1;
            int extensionSize = copyStartIndex + step;
            String extension = extendedSeed.substring(copyStartIndex, extensionSize);
            String reversedExtension = StringUtils.reverse(extension);
            extendedSeed.append(reversedExtension);
            step++;
        }

        // Solution calculation
        int solutionStart = passwordStart - 1;
        int solutionEnd = solutionStart + passwordLength;
        return extendedSeed.substring(solutionStart, solutionEnd);
    }

    public String solveB() {
        long updatedPasswordStart = 100000000000000L + passwordStart;

        StringBuilder extendedSeed = new StringBuilder(seed);
        long minimumLength = updatedPasswordStart + passwordLength;

        int step = 1;
        while(extendedSeed.length() < minimumLength) {
            int copyStartIndex = step - 1;
            int extensionSize = copyStartIndex + step;
            String extension = extendedSeed.substring(copyStartIndex, extensionSize);
            String reversedExtension = StringUtils.reverse(extension);
            extendedSeed.append(reversedExtension);
            step++;
            if(step == 300) {
                println(extendedSeed);
                println();
                break;
            }
        }
        return "";
    }




}
