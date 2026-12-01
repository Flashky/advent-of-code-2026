package com.adventofcode.flashk.day01;

import module java.base;

public class DustyShed {

    private final List<Container> containers = new ArrayList<>();
    private final Comparator<Container> comparator = Comparator.comparingLong(Container::count);

    public DustyShed(List<Integer> identifiers) {
        Map<Integer, Long> counters = identifiers.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        for(Map.Entry<Integer,Long> entry : counters.entrySet()) {
            containers.add(new Container(entry.getKey(), entry.getValue()));
        }
    }

    public long solveA() {
        Queue<Container> containerQueue = new PriorityQueue<>(comparator.reversed());
        containerQueue.addAll(containers);

        return calculateResult(containerQueue);

    }

    public long solveB() {
        Queue<Container> containerQueue = new PriorityQueue<>(comparator);
        containerQueue.addAll(containers);

        return calculateResult(containerQueue);
    }

    private long calculateResult(Queue<Container> containerQueue) {
        return Stream.generate(containerQueue::poll)
                .takeWhile(Objects::nonNull)
                .limit(3)
                .map(Container::id)
                .reduce(1L, Math::multiplyExact);
    }

}