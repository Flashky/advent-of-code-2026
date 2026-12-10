package com.adventofcode.flashk.day10;

import static java.lang.IO.println;

import module java.base;
import com.adventofcode.flashk.common.Vector2;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import org.jetbrains.annotations.NotNull;

@Getter
@Setter
@EqualsAndHashCode
public class Tile implements Comparable<Tile> {

    private static final char WALL = '#';
    private static final char SHELTER = 'S';
    private static final char ROBOT = '@';

    private Vector2 position;
    private char value;

    private boolean visited = false;
    private long distance = Long.MAX_VALUE;
    private Tile parent;

    public Tile(Vector2 position, char value) {
        this.position = position;
        this.value = value;
    }

    public boolean isShelter() {
        return value == SHELTER;
    }

    public boolean isRobot() {
        return value == ROBOT;
    }

    public boolean isEmpty() {
        return value != WALL;
    }

    public void reset() {
        visited = false;
        distance = Long.MAX_VALUE;
    }

    @Override
    public int compareTo(@NotNull Tile o) {
        return Long.compare(distance, o.distance);
    }

}
