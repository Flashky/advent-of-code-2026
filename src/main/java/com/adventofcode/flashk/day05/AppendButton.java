package com.adventofcode.flashk.day05;

public class AppendButton implements Button {

    private final long value;

    public AppendButton(long value) {
        this.value = value;
    }

    @Override
    public long press(long currentValue) {
        long result = (10*currentValue) + value;
        return result <= 9999 ? result : currentValue;
    }

}

