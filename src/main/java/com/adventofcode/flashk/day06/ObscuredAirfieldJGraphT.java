package com.adventofcode.flashk.day06;

import module java.base;
import com.adventofcode.flashk.common.Vector2;
import org.jgrapht.Graph;

import org.jgrapht.alg.shortestpath.DijkstraShortestPath;
import org.jgrapht.graph.DefaultEdge;
import org.jgrapht.graph.SimpleGraph;
import org.jgrapht.nio.dot.DOTExporter;

public class ObscuredAirfieldJGraphT {

    private final Graph<String, DefaultEdge> graph = new SimpleGraph<>(DefaultEdge.class);
    private final String center;

    public ObscuredAirfieldJGraphT(List<String> inputs) {
        ObscuredAirfield obscuredAirfield = new ObscuredAirfield(inputs);
        center = String.valueOf(obscuredAirfield.solveA());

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

    public String solveBOld(String destination, Vector2 p1, Vector2 p2, Vector2 p3) {
        DijkstraShortestPath<String,DefaultEdge> dijkstraShortestPath = new DijkstraShortestPath<>(graph);

        // Calculate distances
        double d1 = dijkstraShortestPath.getPathWeight(destination, "1");
        double d2 = dijkstraShortestPath.getPathWeight(destination, "2");
        double d3 = dijkstraShortestPath.getPathWeight(destination, "3");

        // Calculate inverted forces
        double d1Prop = 1 / d1;
        double d2Prop = 1 / d2;
        double d3Prop = 1 / d3;
        double proportionSum = d1Prop+d2Prop+d3Prop;

        // Calculate weights
        double w1 = d1Prop / proportionSum;
        double w2 = d2Prop / proportionSum;
        double w3 = d3Prop / proportionSum;

        // Apply formula:
        // $X = w_1 \cdot P_1 + w_2 \cdot P_2 + w_3 \cdot P_3$

        double x = w1 * p1.getX() + w2 * p2.getX() + w3 * p3.getX();
        double y = w1 * p1.getY() + w2 * p2.getY() + w3 * p3.getY();

        int finalPosX = (int) Math.ceil(x);
        int finalPosy = (int) Math.ceil(y);
        return finalPosX+","+finalPosy;
    }

    public String solveB(String destination, Vector2 p1, Vector2 p2, Vector2 p3) {


        // Calculate distances
        DijkstraShortestPath<String,DefaultEdge> dijkstraShortestPath = new DijkstraShortestPath<>(graph);
        double distanceCtoX = dijkstraShortestPath.getPathWeight(center, destination);
        double distanceP1toP2 = dijkstraShortestPath.getPathWeight("1","2"); // S2
        double distanceP1toP3 = dijkstraShortestPath.getPathWeight("1","3"); // S3
        double distanceP1toX = dijkstraShortestPath.getPathWeight("1",destination);
        double distanceP2toX = dijkstraShortestPath.getPathWeight("2",destination);
        double distanceP3toX = dijkstraShortestPath.getPathWeight("3",destination);
        int stepsX = Math.abs(p1.getX() - p2.getX()); // s2
        int stepsY = Math.abs(p1.getY() - p2.getY()); // s3

        double u = Math.ceil(stepsX / distanceP1toP2);
        double v = Math.ceil(stepsY / distanceP1toP3);

        // Calculate weights
        double w1 = 1 - u - v;
        double w2 = u;
        double w3 = v;

        // $$u = \frac{s_2}{S_2}, \qquad v = \frac{s_3}{S_3}$$
        // Calculate step proportion, it can be negative if it is at the other side.

        double x = w1 * p1.getX() + w2 * p2.getX() + w3 * p3.getX();
        double y = w1 * p1.getY() + w2 * p2.getY() + w3 * p3.getY();
        int finalPosX = (int) Math.ceil(x);
        int finalPosy = (int) Math.ceil(y);

        return finalPosX+","+finalPosy;
    }
    public void paint() {

        DOTExporter<String, DefaultEdge> exporter = new DOTExporter<>(v -> v);
        Writer writer = new StringWriter();
        exporter.exportGraph(graph, writer);
        System.out.println(writer.toString());
    }
}
