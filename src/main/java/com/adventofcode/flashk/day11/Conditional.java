package com.adventofcode.flashk.day11;

import module java.base;

public enum Conditional {
    GREATER_THAN(">"),
    LESS_THAN("<"),
    NO_CONDITION("");

    private String value;

    Conditional(String value) {
        this.value = value;
    }

    public static Conditional get(String value) {
        return switch (value) {
            case ">" -> GREATER_THAN;
            case "<" -> LESS_THAN;
            case "" -> NO_CONDITION;
            default -> throw new IllegalArgumentException("Not a valid conditional");
        };
    }
}
