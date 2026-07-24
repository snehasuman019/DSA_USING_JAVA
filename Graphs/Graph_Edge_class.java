import java.util.*;

class Edge {
    int src;
    int dest;
    int weight;

    Edge(int src, int dest, int weight) {
        this.src = src;
        this.dest = dest;
        this.weight = weight;
    }
}

public class Graph_Edge_class {

    static void createEdge(ArrayList<Edge> graph, int src, int dest, int weight) {
        graph.add(new Edge(src, dest, weight));
    }
    static void display(ArrayList<Edge> graph) {
        System.out.println("Weighted Edge List:");

        for (Edge e : graph) {
            System.out.println(e.src + " -> " + e.dest + " (Weight = " + e.weight + ")");
        }
    }

    // Main method
    public static void main(String[] args) {

        ArrayList<Edge> graph = new ArrayList<>();

        createEdge(graph, 0, 1, 10);
        createEdge(graph, 0, 2, 5);
        createEdge(graph, 1, 2, 3);
        createEdge(graph, 1, 3, 8);
        createEdge(graph, 2, 3, 2);

        display(graph);
    }
}