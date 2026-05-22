import java.util.*;

public class Graph {
    private ArrayList<ArrayList<Integer>> graph;
    private ArrayList<ArrayList<Edge>> weightedGraph;

    public Graph(int size) {
        graph = new ArrayList<>();
        weightedGraph = new ArrayList<>();

        for (int i = 0; i < size; i++) {
            graph.add(new ArrayList<>());
            weightedGraph.add(new ArrayList<>());
        }
    }

    public void addVertex(Vertex v) {
        graph.add(new ArrayList<>());
        weightedGraph.add(new ArrayList<>());
    }

    public void addEdge(int from, int to) {
        graph.get(from).add(to);
        weightedGraph.get(from).add(new Edge(from, to, 1));
    }

    public void addWeightedEdge(int from, int to, int weight) {
        graph.get(from).add(to);
        weightedGraph.get(from).add(new Edge(from, to, weight));
    }

    public void printGraph() {
        System.out.println("Unweighted graph:");
        for (int i = 0; i < graph.size(); i++) {
            System.out.println(i + " -> " + graph.get(i));
        }
    }

    public void printWeightedGraph() {
        System.out.println("Weighted graph:");
        for (int i = 0; i < weightedGraph.size(); i++) {
            System.out.print(i + " -> ");
            for (Edge edge : weightedGraph.get(i)) {
                System.out.print(edge.getDestination() + "(" + edge.getWeight() + ") ");
            }
            System.out.println();
        }
    }

    public void bfs(int start) {
        boolean[] visited = new boolean[graph.size()];
        Queue<Integer> queue = new LinkedList<>();

        visited[start] = true;
        queue.add(start);

        System.out.print("BFS: ");

        while (!queue.isEmpty()) {
            int current = queue.poll();
            System.out.print(current + " ");

            for (int neighbor : graph.get(current)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.add(neighbor);
                }
            }
        }

        System.out.println();
    }

    public void dfs(int start) {
        boolean[] visited = new boolean[graph.size()];

        System.out.print("DFS: ");
        dfsHelper(start, visited);
        System.out.println();
    }

    private void dfsHelper(int current, boolean[] visited) {
        visited[current] = true;
        System.out.print(current + " ");

        for (int neighbor : graph.get(current)) {
            if (!visited[neighbor]) {
                dfsHelper(neighbor, visited);
            }
        }
    }

    public void dijkstra(int start) {
        int vertices = weightedGraph.size();
        int[] distance = new int[vertices];
        boolean[] visited = new boolean[vertices];

        for (int i = 0; i < vertices; i++) {
            distance[i] = Integer.MAX_VALUE;
            visited[i] = false;
        }

        distance[start] = 0;

        for (int i = 0; i < vertices - 1; i++) {
            int current = -1;
            int minDistance = Integer.MAX_VALUE;

            for (int j = 0; j < vertices; j++) {
                if (!visited[j] && distance[j] < minDistance) {
                    minDistance = distance[j];
                    current = j;
                }
            }

            if (current == -1) {
                break;
            }

            visited[current] = true;

            for (Edge edge : weightedGraph.get(current)) {
                int neighbor = edge.getDestination();
                int weight = edge.getWeight();

                if (!visited[neighbor] && distance[current] != Integer.MAX_VALUE) {
                    int newDistance = distance[current] + weight;

                    if (newDistance < distance[neighbor]) {
                        distance[neighbor] = newDistance;
                    }
                }
            }
        }

        System.out.println("Dijkstra shortest distances from vertex " + start + ":");

        for (int i = 0; i < vertices; i++) {
            if (distance[i] == Integer.MAX_VALUE) {
                System.out.println("Vertex " + i + ": unreachable");
            } else {
                System.out.println("Vertex " + i + ": " + distance[i]);
            }
        }
    }
}