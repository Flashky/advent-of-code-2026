package com.adventofcode.flashk.day06;

import module java.base;
import org.jgrapht.Graph;
import org.jgrapht.graph.DefaultEdge;
import org.jgrapht.graph.SimpleGraph;
import org.jgrapht.nio.dot.DOTExporter;

public class ObscuredAirfieldJGraphT {

    private final Graph<String, DefaultEdge> graph = new SimpleGraph<>(DefaultEdge.class);

    public ObscuredAirfieldJGraphT(List<String> inputs) {

        for(String input : inputs) {
            String[] inputParts = input.split("-");

            String origin = inputParts[0];
            graph.addVertex(origin);

            String[] destinations = inputParts[1].split(",");
            for(String destination : destinations) {
                if(!graph.containsVertex(destination)) {
                    graph.addVertex(destination);
                }
                graph.addEdge(origin, destination);
            }
        }

    }


    public void paint() {

        DOTExporter<String, DefaultEdge> exporter = new DOTExporter<>(v -> v);
        Writer writer = new StringWriter();
        exporter.exportGraph(graph, writer);
        System.out.println(writer.toString());
    }
}
