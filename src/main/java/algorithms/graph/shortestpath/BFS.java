package main.java.algorithms.graph.shortestpath;

import java.util.ArrayDeque;
import java.util.Objects;
import java.util.Queue;

import main.java.datastructures.Edge;
import main.java.datastructures.Graph;

public class BFS {
    private final Graph graph;

    public BFS(Graph graph) {
        this.graph = Objects.requireNonNull(graph, "Graph should not be null.");
    }

    public ResultInfo[] distanceFrom(int source) {
        this.graph.validateVertex(source);

        int vertices = this.graph.getVertexCount();
        ResultInfo[] result = new ResultInfo[vertices];

        // Initialize all vertices as unvisited by setting distance to -1
        // and predecessor to the vertex itself.
        for (int i = 0; i < vertices; i++) {
            result[i] = new ResultInfo(i, -1, i);
        }

        Queue<Integer> queue = new ArrayDeque<>();
        result[source].setDistance(0);
        result[source].setPredecessor(source);
        queue.offer(source);

        while (!queue.isEmpty()) {
            int current = queue.poll();
            int currentDistance = result[current].getDistance();

            for (Edge edge : this.graph.getNeighbors(current)) {
                int neighbor = edge.to();

                if (result[neighbor].getDistance() != -1) {
                    continue;
                }

                result[neighbor].setDistance(currentDistance + 1);
                result[neighbor].setPredecessor(current);

                // Optimization:
                // If only the shortest path to a specific destination is required,
                // return immediately when the destination is discovered (when neighbor == destination).

                queue.offer(neighbor);
            }
        }

        return result;
    }
}
