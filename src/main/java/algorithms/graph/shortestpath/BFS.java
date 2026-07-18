package main.java.algorithms.graph.shortestpath;

import java.util.ArrayDeque;
import java.util.Objects;
import java.util.Queue;

import main.java.datastructures.Edge;
import main.java.datastructures.Graph;

/**
 * Computes shortest paths from a source vertex in an unweighted graph
 * using Breadth-First Search.
 *
 * Every edge must have weight 1.
 *
 * Time Complexity : O(V + E)
 * Space Complexity: O(V)
 */
public class BFS {
    private static final int EDGE_WEIGHT = 1;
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
                int weight = edge.weight();

                if (weight != EDGE_WEIGHT) {
                    throw new IllegalArgumentException(
                        "BFS requires all edge weights to be 1. Found weight "
                        + weight + " for edge " + current + " -> " + neighbor
                    );
                }

                if (result[neighbor].getDistance() != -1) {
                    continue;
                }

                result[neighbor].setDistance(currentDistance + weight);
                result[neighbor].setPredecessor(current);

                // If implementing distanceTo(source, destination),
                // return as soon as the destination is first discovered.
                // In BFS, the first discovery guarantees the shortest path.

                queue.offer(neighbor);
            }
        }

        return result;
    }
}
