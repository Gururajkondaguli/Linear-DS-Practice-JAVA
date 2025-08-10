package NonDSA;

import java.util.*;

public class graph001 {
    private Map<String, List<String>> graph;

    // Constructor
    public graph001() {
        graph = new HashMap<>();
    }

    // Add a vertex
    public void addVertex(String vertex) {
        graph.putIfAbsent(vertex, new ArrayList<>());
    }

    // Add an edge (undirected)
    public void addEdge(String vertex1, String vertex2) {
        graph.get(vertex1).add(vertex2);
        graph.get(vertex2).add(vertex1); // because it's undirected
    }

    // Print the graph
    public void printGraph() {
        for (String vertex : graph.keySet()) {
            System.out.println(vertex + " -> " + graph.get(vertex));
        }
    }

    // Main method to test
    public static void main(String[] args) {
    	graph001 myGraph = new graph001();

        // Add vertices manually
        myGraph.addVertex("A");
        myGraph.addVertex("B");
        myGraph.addVertex("C");
        myGraph.addVertex("D");

        // Add edges manually
        myGraph.addEdge("A", "B");
        myGraph.addEdge("A", "C");
        myGraph.addEdge("B", "D");
        myGraph.addEdge("C", "D");

        // Print the graph
        myGraph.printGraph();
    }
}
