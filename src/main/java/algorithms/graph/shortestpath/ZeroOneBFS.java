package main.java.algorithms.graph.shortestpath;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Objects;

import main.java.datastructures.Edge;
import main.java.datastructures.Graph;

/**
 * Computes shortest paths from a source vertex in a graph whose
 * edge weights are restricted to 0 or 1.
 *
 * Uses a deque instead of a priority queue.
 *
 * Time Complexity : O(V + E)
 * Space Complexity: O(V)
 */
public class ZeroOneBFS {
    private static final int ZERO_EDGE_WEIGHT = 0;
    private static final int ONE_EDGE_WEIGHT = 1;
    private final Graph graph;

    public ZeroOneBFS(Graph graph) {
        this.graph = Objects.requireNonNull(graph, "Graph should not be null.");
    }

    public ResultInfo[] distanceFrom(int source) {
        this.graph.validateVertex(source);

        int vertices = this.graph.getVertexCount();
        ResultInfo[] result = new ResultInfo[vertices];

        for (int i = 0; i < vertices; i++) {
            result[i] = new ResultInfo(i, Integer.MAX_VALUE, i);
        }

        Deque<Integer> deque = new ArrayDeque<>();
        result[source].setDistance(0);
        result[source].setPredecessor(source);
        deque.offerFirst(source);

        while (!deque.isEmpty()) {
            int current = deque.pollFirst();
            int currentDistance = result[current].getDistance();

            // If implementing distanceTo(source, destination),
            // terminate when the destination is removed from the deque.
            // At that point its shortest distance is finalized.

            for (Edge edge : this.graph.getNeighbors(current)) {
                int neighbor = edge.to();
                int weight = edge.weight();

                if (weight != ZERO_EDGE_WEIGHT && weight != ONE_EDGE_WEIGHT) {
                    throw new IllegalArgumentException(
                        "ZeroOneBFS requires all edge weights to be either 0 or 1. Found weight "
                        + weight + " for edge " + current + " -> " + neighbor
                    );
                }

                int newDistance = currentDistance + weight;

                if (result[neighbor].getDistance() > newDistance) {
                    result[neighbor].setDistance(newDistance);
                    result[neighbor].setPredecessor(current);

                    if (weight == ZERO_EDGE_WEIGHT) {
                        deque.offerFirst(neighbor);
                    } else {
                        deque.offerLast(neighbor);
                    }
                }
            }
        }        

        return result;
    }
}
