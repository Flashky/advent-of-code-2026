package com.adventofcode.flashk.day05;

public class DivideButton implements Button {

    private final long value;

    public DivideButton(long value) {
        this.value = value;
    }

    @Override
    public long press(long currentValue) {
        return currentValue / value;
    }


}
