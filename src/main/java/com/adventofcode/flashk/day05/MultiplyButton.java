package com.adventofcode.flashk.day05;

import static java.lang.IO.println;

import module java.base;

public class MultiplyButton implements Button {

    private final long value;

    public MultiplyButton(long value) {
        this.value = value;
    }

    @Override
    public long press(long currentValue) {
        return currentValue * value;
    }


}
