package com.adventofcode.flashk.day06;

import module java.base;
import lombok.Getter;
import lombok.Setter;
import org.jetbrains.annotations.NotNull;

@Getter
public class Vertex implements Comparable<Vertex> {

    private final String id;

    @Setter
    private int degree;

    public Vertex(String id) {
        this.id = id;
    }

    @Override
    public int compareTo(@NotNull Vertex o) {
        return Integer.compare(degree, o.degree);
    }
}



