package com.adventofcode.flashk.day01;

import module java.base;

public class DustyShed {

    private final Map<Integer, List<Integer>> occurrenceMap = new HashMap<>();

    public DustyShed(List<Integer> identifiers) {
        // Count each number occurrence
        Map<Integer, Integer> count = new HashMap<>();
        identifiers.forEach(id -> count.merge(id, 1, Integer::sum));

        // Multimap of occurrences: key = number of occurrences, value = numbers with that many occurrences
        for(Map.Entry<Integer, Integer> entry : count.entrySet()) {
            occurrenceMap.computeIfAbsent(entry.getValue(), k -> new ArrayList<>()).add(entry.getKey());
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

        List<Integer> resultIds = new ArrayList<>();
        topIds.stream().limit(3).forEach(id -> resultIds.addAll(occurrenceMap.get(id)));

        return resultIds.stream().limit(3).reduce(1, Math::multiplyExact);

    }
}
