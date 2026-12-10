package com.adventofcode.flashk.day10;

import static java.lang.IO.println;

import module java.base;
import com.adventofcode.flashk.common.Vector2;

public class Region {

    private final Set<Vector2> directions = Set.of(Vector2.right(), Vector2.left(), Vector2.up(), Vector2.down());

    private final Tile[][] map;
    private final int rows;
    private final int cols;

    private final Set<Tile> shelters = new HashSet<>();
    private final Set<Tile> robots = new HashSet<>();

    public Region(List<String> inputs) {

        // Initialize stats
        rows = inputs.size();
        cols = inputs.getFirst().length();

        // Initialize map
        int row = 0;
        map = new Tile[rows][cols];
        for(String input : inputs) {
            char[] line = input.toCharArray();
            for (int col = 0; col < line.length; col++) {
                Tile tile = new Tile(new Vector2(col, row), line[col]);
                map[row][col] = tile;
                if(tile.isShelter()) {
                    shelters.add(tile);
                } else if(tile.isRobot()) {
                    robots.add(tile);
                }
            }
            row++;
        }
    }

    public long solveA() {
        long result = 0L;
        for(Tile robot : robots) {
            dijkstra(robot);
            result += shelters.stream().mapToLong(Tile::getDistance).min().getAsLong();
            reset();
        }
        return result;
    }

    private void dijkstra(Tile start) {
        start.setDistance(0);

        PriorityQueue<Tile> queue = new PriorityQueue<>();
        queue.add(start);

        while(!queue.isEmpty()) {
            Tile parent = queue.poll();
            parent.setVisited(true);
            Set<Tile> adjacents = getAdjacents(parent);

            for(Tile adjacent : adjacents) {
                if(adjacent.getDistance() > parent.getDistance()+1) {
                    adjacent.setDistance(parent.getDistance()+1);
                    adjacent.setParent(parent);
                    queue.add(adjacent);
                }
            }
        }
    }

    private Set<Tile> getAdjacents(Tile cell) {

        Set<Tile> adjacents = new HashSet<>();
        for(Vector2 dir : directions) {
            Vector2 newPos = Vector2.transform(cell.getPosition(), dir);

            if(isInbounds(newPos.getY(), newPos.getX())) {
                Tile newCell = map[newPos.getY()][newPos.getX()];

                if (newCell.isEmpty() && !newCell.isVisited()) {
                    adjacents.add(newCell);
                }
            }
        }

        return adjacents;

    }

    private boolean isInbounds(int row, int col) {
        return row >= 0 &&  row < rows && col >= 0 && col < cols;
    }

    private void reset() {
        for(int row = 0; row < rows; row++) {
            for(int col = 0; col < cols; col++) {
                map[row][col].reset();
            }
        }
    }
}
