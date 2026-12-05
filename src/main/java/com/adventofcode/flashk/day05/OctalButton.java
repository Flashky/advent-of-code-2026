package com.adventofcode.flashk.day05;

public class OctalButton implements Button {

    @Override
    public long press(long currentValue) {
        String octalNumberFromLong = Long.toOctalString(currentValue);
        return octalNumberFromLong.length() <= 4 ? Long.parseLong(octalNumberFromLong) : currentValue;
    }


}
