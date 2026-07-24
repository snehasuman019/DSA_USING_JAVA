import java.util.*;

public class Bfs{

    static class Edge {
        int src, dest;

        Edge(int s, int d) {
            src = s;
            dest = d;
        }
    }

    static void addEdge(ArrayList<Edge>[] graph, int src, int dest) {
        graph[src].add(new Edge(src, dest));
        graph[dest].add(new Edge(dest, src)); // Undirected graph
    }

    static void bfs(ArrayList<Edge>[] graph, int start) {
        Queue<Integer> q = new LinkedList<>();
        boolean[] visited = new boolean[graph.length];

        q.add(start);

        System.out.print("BFS Traversal: ");

        while (!q.isEmpty()) {
            int curr = q.remove();

            if (!visited[curr]) {
                visited[curr] = true;
                System.out.print(curr + " ");

                for (Edge e : graph[curr]) {
                    if (!visited[e.dest]) {
                        q.add(e.dest);
                    }
                }
            }
        }
    }

    public static void main(String[] args) {

        // Vertices: 0 to 8 (only 2,3,5,7,8 are used)
        int V = 9;
        ArrayList<Edge>[] graph = new ArrayList[V];

        for (int i = 0; i < V; i++) {
            graph[i] = new ArrayList<>();
        }

        // Graph edges
        addEdge(graph, 5, 3);
        addEdge(graph, 5, 7);
        addEdge(graph, 3, 2);
        addEdge(graph, 2, 7);
        addEdge(graph, 7, 8);

        bfs(graph, 5);
    }
}