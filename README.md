## Bonus Task: Dijkstra’s Algorithm

I implemented Dijkstra’s Algorithm to find the shortest path from a starting vertex to all other vertices in a weighted graph.

### What was added

- Added `weight` field to the `Edge` class.
- Updated the graph to store weighted edges.
- Added `dijkstra(int start)` method.
- Added example output in `Main.java`.

### How it works

The algorithm uses:

- `distance[]` to store shortest distances;
- `visited[]` to mark processed vertices;
- simple loops to find the nearest unvisited vertex.

Priority Queue was not used because the task allows arrays and simple loops.

### Example Output

```text
Dijkstra shortest distances from vertex 0:
Vertex 0: 0
Vertex 1: 4
Vertex 2: 2
Vertex 3: 9
Vertex 4: 5
```




