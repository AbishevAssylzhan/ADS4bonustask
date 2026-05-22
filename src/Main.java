public class Main {
    public static void main(String[] args) {
        Experiment experiment = new Experiment();
        experiment.runMultipleTests();
        experiment.printResults();

        System.out.println();
        System.out.println("Bonus Task: Dijkstra's Algorithm");

        Graph graph = new Graph(5);

        graph.addWeightedEdge(0, 1, 4);
        graph.addWeightedEdge(0, 2, 2);
        graph.addWeightedEdge(1, 2, 5);
        graph.addWeightedEdge(1, 3, 10);
        graph.addWeightedEdge(2, 4, 3);
        graph.addWeightedEdge(4, 3, 4);
        graph.addWeightedEdge(3, 4, 11);

        graph.printWeightedGraph();

        System.out.println();

        graph.dijkstra(0);
    }
}