package com.adventofcode.flashk.day06;

import static java.lang.IO.println;

import module java.base;
import org.jgrapht.Graph;
import org.jgrapht.graph.DefaultEdge;
import org.jgrapht.graph.SimpleGraph;
import org.jgrapht.nio.dot.DOTExporter;

public class ObscuredAirfield {

    private final Map<String, List<String>> adjacencyMap = new HashMap<>();

    public ObscuredAirfield(List<String> inputs) {

        for(String input : inputs) {
            String[] inputParts = input.split("-");

            // Add origin vertex
            String origin = inputParts[0];
            adjacencyMap.putIfAbsent(inputParts[0], new ArrayList<>());

            // Add destination vertices and edges
            String[] destinations = inputParts[1].split(",");
            for(String destination : destinations) {
                adjacencyMap.putIfAbsent(destination, new ArrayList<>());
                adjacencyMap.get(origin).add(destination);
                adjacencyMap.get(destination).add(origin);

            }
        }

    }

    public long solveA() {

        while(adjacencyMap.size() > 1) {
            int minDegrees = minDegrees();
            Set<String> verticesToRemove = deleteVertices(minDegrees);
            for(String id : verticesToRemove) {
                removeVertex(id);
            }
        }
        return Long.parseLong(adjacencyMap.keySet().stream().toList().getFirst());
    }

    private void removeVertex(String id) {
        List<String> adjacents = adjacencyMap.get(id);

        for(String adjacent : adjacents) {
            adjacencyMap.get(adjacent).remove(id);
        }

        adjacencyMap.remove(id);
    }

    private Set<String> deleteVertices(int minDegrees) {
        Set<String> verticesToRemove = new HashSet<>();
        for(Map.Entry<String, List<String>> entry : adjacencyMap.entrySet()) {

            List<String> adjacents = entry.getValue();
            if(adjacents.size() == minDegrees) {
                String id =  entry.getKey();
                verticesToRemove.add(id);
            }
        }
        return verticesToRemove;
    }

    public int minDegrees() {
        int minDegrees = Integer.MAX_VALUE;
        for(Map.Entry<String, List<String>> entry : adjacencyMap.entrySet()) {
            if(entry.getValue().size() < minDegrees) {
                minDegrees = entry.getValue().size();
            }
        }

        return minDegrees;
    }
}
