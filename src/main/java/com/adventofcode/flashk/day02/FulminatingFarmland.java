package com.adventofcode.flashk.day02;

import module java.base;

public class FulminatingFarmland {

    private static final char RED = 'r';
    private static final char ORANGE = 'o';
    private static final char YELLOW = 'y';
    private static final char GREEN = 'g';
    private static final char BLUE = 'b';
    private static final char VIOLET = 'v';
    private final char[] pattern = {RED, ORANGE, YELLOW, GREEN, BLUE, VIOLET};
    private final Map<Character, Map<Character,Integer>> distances = new HashMap<>();

    private final String input;

    public FulminatingFarmland(String input) {
        this.input = input;

        // Red distance
        Map<Character, Integer> distanceMap = new HashMap<>();
        distanceMap.put(ORANGE, 1);
        distanceMap.put(YELLOW, 2);
        distanceMap.put(GREEN, 3);
        distanceMap.put(BLUE, 4);
        distanceMap.put(VIOLET, 5);
        distanceMap.put(RED, 6);
        distances.put(RED, distanceMap);

        // Orange distance
        distanceMap = new HashMap<>();
        distanceMap.put(YELLOW, 1);
        distanceMap.put(GREEN, 2);
        distanceMap.put(BLUE, 3);
        distanceMap.put(VIOLET, 4);
        distanceMap.put(RED, 5);
        distanceMap.put(ORANGE, 6);
        distances.put(ORANGE, distanceMap);

        // Yellow distance
        distanceMap = new HashMap<>();
        distanceMap.put(GREEN, 1);
        distanceMap.put(BLUE, 2);
        distanceMap.put(VIOLET, 3);
        distanceMap.put(RED, 4);
        distanceMap.put(ORANGE, 5);
        distanceMap.put(YELLOW, 6);
        distances.put(YELLOW, distanceMap);

        // Green distance
        distanceMap = new HashMap<>();
        distanceMap.put(BLUE, 1);
        distanceMap.put(VIOLET, 2);
        distanceMap.put(RED, 3);
        distanceMap.put(ORANGE, 4);
        distanceMap.put(YELLOW, 5);
        distanceMap.put(GREEN, 6);
        distances.put(GREEN, distanceMap);

        // Blue distance
        distanceMap = new HashMap<>();
        distanceMap.put(VIOLET, 1);
        distanceMap.put(RED, 2);
        distanceMap.put(ORANGE, 3);
        distanceMap.put(YELLOW, 4);
        distanceMap.put(GREEN, 5);
        distanceMap.put(BLUE, 6);
        distances.put(BLUE, distanceMap);

        // Violet distance
        distanceMap = new HashMap<>();
        distanceMap.put(RED, 1);
        distanceMap.put(ORANGE, 2);
        distanceMap.put(YELLOW, 3);
        distanceMap.put(GREEN, 4);
        distanceMap.put(BLUE, 5);
        distanceMap.put(VIOLET, 6);
        distances.put(VIOLET, distanceMap);

    }

    public long solveA() {
        return execute(input.toCharArray());
    }

    public long solveB() {
        return execute(rearrangeProgram());
    }

    private long execute(char[] program) {
        long result = 0;
        char currentWaypoint = RED;
        for (char nextWaypoint : program) {
            result += distances.get(currentWaypoint).get(nextWaypoint);
            currentWaypoint = nextWaypoint;
        }
        return result;
    }

    private char[] rearrangeProgram() {
        // Count each waypoint occurrence
        Map<Character, Integer> instructionRecountMap = new HashMap<>();
        for (char instruction : input.toCharArray()) {
            instructionRecountMap.put(instruction, instructionRecountMap.getOrDefault(instruction, 0) + 1);
        }

        // Restructure waypoints by color groups from left to right: [red > violet > blue > green > yellow > orange]
        StringBuilder sb = new StringBuilder();
        int maxSteps = pattern.length;
        for(int i = maxSteps; i > 0; i--) {
            int count = instructionRecountMap.getOrDefault(pattern[i % maxSteps], 0);
            sb.repeat(pattern[i % maxSteps], count);
        }

        // Rebuild the program
        return sb.toString().toCharArray();
    }


}
