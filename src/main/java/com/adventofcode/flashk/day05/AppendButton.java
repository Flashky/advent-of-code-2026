package com.adventofcode.flashk.day05;

import static java.lang.IO.println;

import module java.base;

public class AppendButton implements Button {

    private final long value;

    public AppendButton(long value) {
        this.value = value;
    }

    @Override
    public long press(long currentValue) {
        return (10*currentValue) + value;
    }

}

