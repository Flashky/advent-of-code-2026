package com.adventofcode.flashk.day03;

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
        Queue<Vector2> remainingTrees = new LinkedList<>(trees);
        while(!remainingTrees.isEmpty()) {
            result += countSquares(remainingTrees.poll());
        }

        return result;
    }
    public long solveB() {

        long result = 0;
        Queue<Vector2> remainingTrees = new LinkedList<>(trees);
        while(!remainingTrees.isEmpty()) {
            Vector2 tree = remainingTrees.poll();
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
        // Calculate movement deltas
        int xDeltaKnight = -(treeCandidate.getY() - treeStart.getY()); // Move to the left
        int yDeltaKnight = treeCandidate.getX() - treeStart.getX(); // Move down

        // Calculate two new positions like parallel knight movements from the start and candidate trees
        // If both movements end up on a valid tree position, then we have a rotated square
        return isValidPosition(treeStart, xDeltaKnight, yDeltaKnight) &&
                isValidPosition(treeCandidate, xDeltaKnight, yDeltaKnight);

    }

    private boolean isValidPosition(Vector2 start, int xDelta, int yDelta) {
        Vector2 newPos = new Vector2(start);
        newPos.transformX(xDelta);
        newPos.transformY(yDelta);

        return (newPos.getX() >= 0) && (newPos.getY() >= 0)
                && (newPos.getY() < rows) && (newPos.getX() < cols)
                && (map[newPos.getY()][newPos.getX()] == TREE);
    }
}
