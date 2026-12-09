package com.adventofcode.flashk.day09;

import static java.lang.IO.println;

import module java.base;
import com.adventofcode.flashk.common.Vector2;

public class PeacefulParlor {

    private static final char OBSTRUCTION = '#';
    private static final char DAMAGED = '.';
    private static final char VERTICAL_TRACE = '|';
    private static final char HORIZONTAL_TRACE = '-';
    private static final char CORNER_BELOW_TO_RIGHT_TRACE = 'F';
    private static final char CORNER_BELOW_TO_LEFT_TRACE = '7';
    private static final char CORNER_ABOVE_TO_RIGHT_TRACE = 'L';
    private static final char CORNER_ABOVE_TO_LEFT_TRACE = 'J';

    /*
    private final Set<Vector2> directions = Set.of(Vector2.right(), Vector2.left(),
            Vector2.up(), Vector2.down(),
            Vector2.upLeft(), Vector2.upRight(),
            Vector2.downLeft(), Vector2.downRight());
*/
    private final Map<Character,Set<Vector2>> tracesDirections = new HashMap<>();

    private final char[][] map;
    private final int rows;
    private final int cols;
    private final Map<Character,Integer> tilePrintTimes = new HashMap<>();

    public PeacefulParlor(char[][] input) {
        this.map = input;
        this.rows = input.length;
        this.cols = input[0].length;
        this.tilePrintTimes.put(VERTICAL_TRACE, 2);
        this.tilePrintTimes.put(HORIZONTAL_TRACE, 3);
        this.tilePrintTimes.put(CORNER_BELOW_TO_RIGHT_TRACE, 5);
        this.tilePrintTimes.put(CORNER_BELOW_TO_LEFT_TRACE, 7);
        this.tilePrintTimes.put(CORNER_ABOVE_TO_RIGHT_TRACE, 11);
        this.tilePrintTimes.put(CORNER_ABOVE_TO_LEFT_TRACE, 13);

        // Directions
        this.tracesDirections.put(VERTICAL_TRACE, Set.of(Vector2.up(), Vector2.down()));
        this.tracesDirections.put(HORIZONTAL_TRACE, Set.of(Vector2.left(), Vector2.right()));
        this.tracesDirections.put(CORNER_BELOW_TO_RIGHT_TRACE, Set.of(Vector2.up(), Vector2.right()));
        this.tracesDirections.put(CORNER_BELOW_TO_LEFT_TRACE, Set.of(Vector2.up(), Vector2.left()));
        this.tracesDirections.put(CORNER_ABOVE_TO_RIGHT_TRACE, Set.of(Vector2.down(), Vector2.right()));
        this.tracesDirections.put(CORNER_ABOVE_TO_LEFT_TRACE, Set.of(Vector2.down(), Vector2.left()));
    }

    public long solveA() {
        deduce();
        return calculateTotalPrintTime();
    }

    private void deduce() {

        boolean mapHasModified;
        do {
            mapHasModified = false;

            // Algoritmo de búsqueda de traces - Si encuentra una hay que poner mapHasModified = true
            for(int row = 0; row < rows; row++) {
                for (int col = 0; col < cols; col++) {
                    mapHasModified = mapHasModified || deduce(row, col);
                }
            }

        } while(mapHasModified);

    }

    private boolean deduce(int row, int col) {
        if (map[row][col] != DAMAGED) {
            return false;
        }
        Vector2 tilePos = new Vector2(col, row);

        Set<Character> candidates = initializeCandidates(row, col);

        // Remove not valid positions because obstructions or out of bounds
        Iterator<Character> candidatesIterator = candidates.iterator();
        while(candidatesIterator.hasNext()) {
            char candidate = candidatesIterator.next();
            Set<Vector2> directions = tracesDirections.get(candidate);
            for (Vector2 direction : directions) {
                Vector2 otherTilePos = Vector2.transform(tilePos, direction);
                if (!isInbounds(otherTilePos) || map[otherTilePos.getY()][otherTilePos.getX()] == OBSTRUCTION) {
                    candidatesIterator.remove();
                }
            }
        }



        if(candidates.size() == 1) {
            map[row][col] = candidates.stream().findFirst().get();
            return true;
        }

        return false;

    }

    private Set<Character> initializeCandidates(int row, int col) {
        Set<Character> candidates = new HashSet<>();
        candidates.add(VERTICAL_TRACE);
        candidates.add(HORIZONTAL_TRACE);
        candidates.add(CORNER_BELOW_TO_LEFT_TRACE);
        candidates.add(CORNER_BELOW_TO_RIGHT_TRACE);
        candidates.add(CORNER_ABOVE_TO_LEFT_TRACE);
        candidates.add(CORNER_ABOVE_TO_RIGHT_TRACE);

        // Filter horizontal
        if(col == 0) {
            candidates.remove(HORIZONTAL_TRACE);
            candidates.remove(CORNER_BELOW_TO_LEFT_TRACE);
            candidates.remove(CORNER_ABOVE_TO_LEFT_TRACE);
        } else if(col+1 == cols) {
            candidates.remove(HORIZONTAL_TRACE);
            candidates.remove(CORNER_BELOW_TO_RIGHT_TRACE);
            candidates.remove(CORNER_ABOVE_TO_RIGHT_TRACE);
        }

        // Filter vertical
        if(row == 0) {
            candidates.remove(VERTICAL_TRACE);
            candidates.remove(CORNER_ABOVE_TO_RIGHT_TRACE);
            candidates.remove(CORNER_ABOVE_TO_LEFT_TRACE);
        } else if(row+1 == rows) {
            candidates.remove(VERTICAL_TRACE);
            candidates.remove(CORNER_BELOW_TO_RIGHT_TRACE);
            candidates.remove(CORNER_BELOW_TO_LEFT_TRACE);
        }

        return candidates;
    }

    private long calculateTotalPrintTime() {
        long result = 0;
        for(int row = 0; row < rows; row++) {
            for(int col = 0; col < cols; col++) {
                if(map[row][col] != OBSTRUCTION && map[row][col] != DAMAGED) {
                    result += calculateTilePrintTime(row, col);
                }
            }
        }
        return result;
    }

    private long calculateTilePrintTime(int row, int col) {
        long tilePrintTime = tilePrintTimes.get(map[row][col]);
        long positionFactor = 1L + row + (1000L *col);
        return positionFactor * tilePrintTime;
    }

    /*
    private Set<Vector2> getAdjacentTiles(int row, int col) {
        Set<Vector2> adjacentTiles = new HashSet<>();

        Vector2 position = new Vector2(col, row);
        for(Vector2 direction : directions) {
            Vector2 nextPos = Vector2.transform(position, direction);
            if(isInbounds(nextPos) && map[nextPos.getY()][nextPos.getX()] != OBSTRUCTION){
                adjacentTiles.add(nextPos);
            }
        }

        return adjacentTiles;
    }*/

    private boolean isInbounds(Vector2 pos) {
        return (pos.getY() >= 0 && pos.getY() < rows && pos.getX() >= 0 && pos.getX() < cols);
    }

    private boolean isInbounds(int row, int col) {
        return (row >= 0 && row < rows && col >= 0 && col < cols);
    }



}
