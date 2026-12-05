package com.adventofcode.flashk.day05;

public class MultiplyButton implements Button {

    private final long value;

    public MultiplyButton(long value) {
        this.value = value;
    }

    @Override
    public long press(long currentValue) {
        long result = currentValue * value;
        return result <= 9999 ? result : currentValue;
    }


}
