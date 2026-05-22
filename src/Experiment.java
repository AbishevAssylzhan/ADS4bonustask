public class Experiment {

    public void runMultipleTests() {
        testGraph(10);
        testGraph(30);
        testGraph(100);
    }

    private void testGraph(int size) {
        Graph graph = new Graph(size);

        for (int i = 0; i < size - 1; i++) {
            graph.addEdge(i, i + 1);
        }

        for (int i = 0; i < size - 2; i++) {
            graph.addEdge(i, i + 2);
        }

        System.out.println("Graph size: " + size);

        if (size == 10) {
            graph.printGraph();
        }

        long start = System.nanoTime();
        graph.bfs(0);
        long end = System.nanoTime();
        System.out.println("BFS time: " + (end - start) + " ns");

        start = System.nanoTime();
        graph.dfs(0);
        end = System.nanoTime();
        System.out.println("DFS time: " + (end - start) + " ns");

        System.out.println();
    }

    public void runTraversals(Graph g) {
        g.bfs(0);
        g.dfs(0);
    }

    public void printResults() {
        System.out.println("BFS and DFS complexity is O(V + E).");
    }
}