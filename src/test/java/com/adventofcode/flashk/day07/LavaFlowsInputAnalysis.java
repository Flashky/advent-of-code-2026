package com.adventofcode.flashk.day07;

import static java.lang.IO.println;

import module java.base;
import com.adventofcode.flashk.common.Vector2;
import org.jgrapht.Graph;
import org.jgrapht.graph.DefaultEdge;
import org.jgrapht.graph.SimpleDirectedGraph;
import org.jgrapht.nio.dot.DOTExporter;

public class LavaFlowsInputAnalysis {

    private static final Pattern INPUT_BASE_LOCATION_ID = Pattern.compile("(\\w*)");
    private static final Pattern AT_LOCATION = Pattern.compile("(\\w*) is at ([-]?\\d+,[-]?\\d+)");
    private static final Pattern IS_FROM_LOCATION = Pattern.compile("(\\w*) is ([+-]?\\d+,[+-]?\\d+) from (\\w*)");
    private static final Pattern BETWEEN_LOCATION = Pattern.compile("(\\w*) is between (\\w*) and (\\w*)");
    
    public LavaFlowsInputAnalysis(List<String> inputs) {

        Map<String, Integer> startsWith = new HashMap<>();

        // Esta parte del algoritmo demuestra que se pierden elementos por el camino
        // De 824 líneas pasamos a 624 elementos
        for(String input : inputs) {
            Matcher matcher = INPUT_BASE_LOCATION_ID.matcher(input);
            if(matcher.find()) {
                String locationId = matcher.group(1);
                startsWith.putIfAbsent(locationId, 0);
                startsWith.put(locationId, startsWith.get(locationId)+1);
            }
        }

        // TODO faltarían por añadir los elementos que están a 0.

        Map<Integer, Set<String>> totalCount = new HashMap<>();
        for(Map.Entry<String,Integer> entry : startsWith.entrySet()) {
            int count = entry.getValue();
            totalCount.putIfAbsent(count, new HashSet<>());
            totalCount.get(count).add(entry.getKey());
        }
        println("mapa de recuento");
        
        // Visual graph analysis
        Graph<String, DefaultEdge> graph = buildGraph(inputs);
        paintGraph(graph);
    }

    private void paintGraph(Graph<String, DefaultEdge> graph) {
        //Create the exporter (with ID provider)
        DOTExporter<String, DefaultEdge> exporter2=new DOTExporter<>(v -> v.toString());
        Writer writer = new StringWriter();
        exporter2.exportGraph(graph, writer);
        System.out.println(writer.toString());

    }

    private Graph<String, DefaultEdge> buildGraph(List<String> inputs) {
        Graph<String, DefaultEdge> graph = new SimpleDirectedGraph<>(DefaultEdge.class);

        for(String input : inputs) {

            if(input.contains("at")) {
                Matcher matcher = AT_LOCATION.matcher(input);
                if(matcher.find()) {
                    String id = matcher.group(1);
                    if(!graph.containsVertex(id)) {
                        graph.addVertex(id);
                    }
                }
            } else if(input.contains("from")) {
                Matcher matcher = IS_FROM_LOCATION.matcher(input);
                if(matcher.find()) {
                    String id = matcher.group(1);
                    String relativeId = matcher.group(3);
                    if(!graph.containsVertex(id)) {
                        graph.addVertex(id);
                    }
                    
                    if(!graph.containsVertex(relativeId)) {
                        graph.addVertex(relativeId);
                    }
                    
                    graph.addEdge(id, relativeId); 
                    // Optionalmente:
                    //graph.addEdge(relativeId, id);
                }
            } else {
                Matcher matcher = BETWEEN_LOCATION.matcher(input);
                if(matcher.find()) {
                    String id = matcher.group(1);
                    String relativeIdA = matcher.group(2);
                    String relativeIdB = matcher.group(3);
                    if(!graph.containsVertex(id)) {
                        graph.addVertex(id);
                    }
                    if(!graph.containsVertex(relativeIdA)) {
                        graph.addVertex(relativeIdA);
                    }
                    if(!graph.containsVertex(relativeIdB)) {
                        graph.addVertex(relativeIdB);
                    }
                    graph.addEdge(id, relativeIdA);
                    graph.addEdge(id, relativeIdB);
                    
                }
            }

        }
        
        return graph;
    }
    
}
