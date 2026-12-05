package com.adventofcode.flashk.day05;

import static java.lang.IO.println;

import module java.base;

public class BackspaceButton implements Button {

    @Override
    public long press(long currentValue) {
        String currentValueString = String.valueOf(currentValue);

        if(currentValueString.length() == 1) {
            return 0;
        }
        String removedValueString = currentValueString.substring(0, currentValueString.length()-1);
        return Long.parseLong(removedValueString);
    }
}
