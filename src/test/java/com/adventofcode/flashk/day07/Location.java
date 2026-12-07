package com.adventofcode.flashk.day07;

import static java.lang.IO.println;

import module java.base;
import com.adventofcode.flashk.common.Vector2;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Location {

    private final String id;
    @Setter
    private Vector2 pos;
    private final Vector2 relativePos;
    private final List<String> childs = new ArrayList<>();
    @Setter
    private boolean visited = false;

    public Location(String id) {
        this.id = id;
        this.relativePos = null;
    }

    public Location(String id, Vector2 pos) {
        this.id = id;
        this.pos = pos;
        this.relativePos = null;
    }

    public Location(String id, Vector2 relativePos, String locationId) {
        this.id = id;
        this.relativePos = relativePos;
        this.childs.add(locationId);
    }

    public Location(String id, String locationIdA, String locationIdB) {
        this.id = id;
        this.relativePos = null;
        this.childs.add(locationIdA);
        this.childs.add(locationIdB);
    }
}
