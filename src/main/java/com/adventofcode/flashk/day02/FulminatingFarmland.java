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

        distances.put(RED, generateDistanceMap(0));
        distances.put(ORANGE, generateDistanceMap(1));
        distances.put(YELLOW, generateDistanceMap(2));
        distances.put(GREEN, generateDistanceMap(3));
        distances.put(BLUE, generateDistanceMap(4));
        distances.put(VIOLET, generateDistanceMap(5));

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

    private Map<Character, Integer> generateDistanceMap(int waypointIndex) {
        Map<Character, Integer> distanceMap = new HashMap<>();

        for(int i = 0; i < pattern.length; i++) {
            int distance = pattern.length;
            if(i < waypointIndex) {
                distance = pattern.length - (waypointIndex - i);
            } else if(i > waypointIndex) {
                distance = i - waypointIndex;
            }
            distanceMap.put(pattern[i], distance);
        }

        return distanceMap;

    }

}
