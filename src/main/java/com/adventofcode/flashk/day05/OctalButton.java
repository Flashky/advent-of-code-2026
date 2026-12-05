package com.adventofcode.flashk.day05;

import module java.base;

public class OctalButton implements Button {

    @Override
    public long press(long currentValue) {
        String octalNumberFromLong = Long.toOctalString(currentValue);
        return Long.parseLong(octalNumberFromLong);
    }


}
