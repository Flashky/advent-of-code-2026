package com.adventofcode.flashk.day03;

import static java.lang.IO.println;

import module java.base;
import com.adventofcode.flashk.common.Vector2;

public class FoggyForest {

    private static final char TREE = '#';
    private static final char EMPTY = '.';

    private final char[][] map;
    private final int rows;
    private final int cols;
    private final List<Vector2> trees = new ArrayList<>();

    public FoggyForest(char[][] input) {
        this.map = input;
        this.rows = input.length;
        this.cols = input[0].length;

        for(int row = 0; row < rows; row++) {
            for(int col = 0; col < cols; col++) {
                if(map[row][col] == TREE) {
                    trees.add(new Vector2(col, row));
                }
            }
        }
    }

    public long solveA() {
        long result = 0;
        for(Vector2 tree : trees) {
            result += countSquares(tree);
        }

        return result;
    }

    private long countSquares(Vector2 pos) {
        long count = 0;
        int startCol = pos.getX();
        int startRow = pos.getY();

        for(int col = startCol+1; col < cols; col++) {
            if(hasSquare(startRow, startCol, col)) {
                count++;
            }
        }

        return count;

    }

    private long countRotatedSquares(Vector2 pos) {
        long count = 0;

        return count;
    }

    private boolean hasSquare(int startRow, int startCol, int endCol) {
        // Top-right corner
        if(map[startRow][endCol] == EMPTY) {
            return false;
        }

        int distance = endCol - startCol;
        int endRow = startRow + distance;

        if(endRow >= rows) {
            return false;
        }

        // Bottom-left and bottom-right corners
        return map[endRow][startCol] == TREE && map[endRow][endCol] == TREE;
    }

    public long solveB() {
        return 0;
    }
}
