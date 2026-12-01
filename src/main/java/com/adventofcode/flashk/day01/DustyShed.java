package com.adventofcode.flashk.day01;

import module java.base;

public class DustyShed {

    private final Map<Integer, List<Integer>> occurrenceMap = new HashMap<>();

    public DustyShed(List<Integer> identifiers) {
        // Count each number occurrence
        Map<Integer, Integer> count = new HashMap<>();
        for(int id : identifiers) {
            if(count.containsKey(id)) {
                count.put(id, count.get(id)+1);
            } else {
                count.put(id, 1);
            }
        }

        // Create a map of occurrences, list of numbers that had x number of occurrences
        for(Map.Entry<Integer, Integer> entry : count.entrySet()) {
            int countValue = entry.getValue();
            occurrenceMap.putIfAbsent(countValue, new ArrayList<>());
            occurrenceMap.get(countValue).add(entry.getKey());
        }
    }

    public long solveA() {

        List<Integer> maxValues = occurrenceMap.keySet().stream()
                .sorted(Collections.reverseOrder())
                .toList();

        return calculateResult(maxValues);
    }

    public long solveB() {

        List<Integer> minValues = occurrenceMap.keySet().stream()
                .sorted()
                .toList();

        return calculateResult(minValues);
    }

    private long calculateResult(List<Integer> topIds) {
        long result = 1;
        int foundItems = 0;
        for(int value : topIds) {
            List<Integer> ids = occurrenceMap.get(value);
            for(Integer id : ids) {
                if(foundItems < 3) {
                    foundItems++;
                    result *= id;
                }
            }
        }
        return result;
    }
}
