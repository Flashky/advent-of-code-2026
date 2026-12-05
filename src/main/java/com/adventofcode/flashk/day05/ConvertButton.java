package com.adventofcode.flashk.day05;

import module java.base;

public class ConvertButton implements Button {

    private final String startValue;
    private final String endValue;

    public ConvertButton(long startValue, long endValue) {
        this.startValue = String.valueOf(startValue);
        this.endValue = String.valueOf(endValue);
    }

    @Override
    public long press(long currentValue) {
        String currentValueString = String.valueOf(currentValue);
        String replacedValue = currentValueString.replaceAll(startValue, endValue);
        return Long.parseLong(replacedValue);
    }


}
