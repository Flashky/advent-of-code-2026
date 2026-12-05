package com.adventofcode.flashk.day05;

import static java.lang.IO.println;

import module java.base;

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

    public long solveB() {

        Set<Long> foundNumbers = new HashSet<>();
        foundNumbers.add(0L);

        Queue<MicrowaveState> microwaveStates = new ArrayDeque<>(nextButtons(0L));

        while(!microwaveStates.isEmpty()) {

            // Generate the next possible microwave status
            MicrowaveState nextState = microwaveStates.poll();
            Button nextButton = nextState.nextButton();
            long nextValue = nextButton.press(nextState.initialValue());

            if(!foundNumbers.contains(nextValue)) {
                // Anytime a new number is found, add all buttons to the queue, as there is a new path over there
                foundNumbers.add(nextValue);
                microwaveStates.addAll(nextButtons(nextValue));
            }
        }

        return foundNumbers.stream().mapToLong(Long::longValue).sum();

    }

    private List<MicrowaveState> nextButtons(long nextValue) {
        return buttons.stream().map(nextButton -> new MicrowaveState(nextValue, nextButton)).toList();
    }

}
