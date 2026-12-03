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
    public long solveB() {

        long result = 0;
        for(Vector2 tree : trees) {
            // First count normal squares, then rotated squares
            result += countSquares(tree);
            result += countRotatedSquares(tree);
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

        // Search for candidates, we look for candidates only on the lower-right quadrant.
        List<Vector2> treeCandidates = trees.stream()
                .filter(otherTree -> otherTree != pos)
                .filter(otherTree -> otherTree.getX() > pos.getX())
                .filter(otherTree -> otherTree.getY() > pos.getY())
                .toList();

        int result = 0;
        int startCol = pos.getX();
        int startRow = pos.getY();

        for(Vector2 treeCandidate : treeCandidates) {
            if(hasRotatedSquare(pos, treeCandidate)) {
                count++;
            }
        }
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

    private boolean hasRotatedSquare(Vector2 treeStart, Vector2 treeCandidate) {
        // Calculate the movement distance. Both values will be always positive.
        int xDelta = treeCandidate.getX() - treeStart.getX();
        int yDelta = treeCandidate.getY() - treeStart.getY();

        // Two parallel knight-like moves
        int xDeltaKnight = -yDelta; // Move to the left
        int yDeltaKnight = xDelta; // Move down

        // First "knight" movement, from tree start:
        Vector2 newPos = new Vector2(treeStart);
        newPos.transformX(xDeltaKnight);
        newPos.transformY(yDeltaKnight);

        if((newPos.getX() < 0) || newPos.getY() >= rows){
            return false;
        }

        if(map[newPos.getY()][newPos.getX()] == EMPTY) {
            return false;
        }

        // Second "knight" movement, from candidate:
        newPos = new Vector2(treeCandidate);
        newPos.transformX(xDeltaKnight);
        newPos.transformY(yDeltaKnight);

        if((newPos.getX() < 0) || newPos.getY() >= rows){
            return false;
        }

        return map[newPos.getY()][newPos.getX()] == TREE;

    }


}
