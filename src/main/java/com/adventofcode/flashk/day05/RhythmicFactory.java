package com.adventofcode.flashk.day05;

import static java.lang.IO.println;

import module java.base;
import org.apache.commons.collections4.CollectionUtils;

public class RhythmicFactory {

    private static final int MAX_BUTTON_PRESSES = 3;
    private static final Pattern APPEND_PATTERN = Pattern.compile("\\[(\\d)\\]");
    private static final Pattern MULTIPLY_PATTERN = Pattern.compile("\\[\\*(\\d)\\]");
    private static final Pattern DIVIDE_PATTERN = Pattern.compile("\\[\\/(\\d)\\]");
    private static final Pattern CONVERT_PATTERN = Pattern.compile("\\[(\\d)->(\\d)\\]");

    private final List<Button> buttons = new ArrayList<>();

    public RhythmicFactory(String input) {
        Matcher matcher = APPEND_PATTERN.matcher(input);
        while(matcher.find()) {
            buttons.add(new AppendButton(Long.parseLong(matcher.group(1))));
        }

        matcher = MULTIPLY_PATTERN.matcher(input);
        while(matcher.find()) {
            buttons.add(new MultiplyButton(Long.parseLong(matcher.group(1))));
        }

        matcher = DIVIDE_PATTERN.matcher(input);
        while(matcher.find()) {
            buttons.add(new DivideButton(Long.parseLong(matcher.group(1))));
        }

        matcher = CONVERT_PATTERN.matcher(input);
        while(matcher.find()) {
            long startValue = Long.parseLong(matcher.group(1));
            long endValue = Long.parseLong(matcher.group(2));
            buttons.add(new ConvertButton(startValue, endValue));
        }

        buttons.add(new BackspaceButton());
        buttons.add(new OctalButton());
    }

    public long solveA() {
        Set<Long> distinctNumbers = press(0, 0);
        return distinctNumbers.stream().mapToLong(Long::longValue).sum();
    }

    public long solveB() {


        return 0;
    }

    private Set<Long> press(int numberOfPresses, long currentValue) {

        if(numberOfPresses == MAX_BUTTON_PRESSES) {
            Set<Long> distinctNumbers = new HashSet<>();
            distinctNumbers.add(currentValue);
            return distinctNumbers;
        }

        Set<Long> distinctNumbers = new HashSet<>();
        for(Button nextButton : buttons) {
            long nextValue = nextButton.press(currentValue);
            distinctNumbers.addAll(press(numberOfPresses+1, nextValue));
        }

        return distinctNumbers;
    }
}
