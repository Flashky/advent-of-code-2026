package com.adventofcode.flashk.day10;

import static java.lang.IO.println;

import module java.base;

public class IcyExpanse {

    private final List<Region> regions = new ArrayList<>();

    public IcyExpanse(List<String> inputs){
        int regionStartRow = 0;
        int regionLines = 0;
        for(String input : inputs) {
            if(input.isBlank()) {
                regions.add(new Region(inputs.stream().skip(regionStartRow).limit(regionLines).toList()));
                regionStartRow += regionLines + 1;
                regionLines = 0;
            } else {
                regionLines++;
            }
        }

        //regionStartRow += - 1;
        regions.add(new Region(inputs.stream().skip(regionStartRow).toList()));
        println("test");
    }

    public long solveA() {
        return regions.stream().mapToLong(Region::solveA).reduce(1L, Math::multiplyExact);
    }
}
