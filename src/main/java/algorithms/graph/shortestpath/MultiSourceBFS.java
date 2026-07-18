package main.java.algorithms.graph.shortestpath;

import java.util.ArrayDeque;
import java.util.Objects;
import java.util.Queue;

import main.java.datastructures.Edge;
import main.java.datastructures.Graph;

/**
 * Computes the shortest distance from the nearest source
 * to every reachable vertex in an unweighted graph.
 *
 * Time Complexity : O(V + E)
 * Space Complexity: O(V)
 */
public class MultiSourceBFS {
    private static final int EDGE_WEIGHT = 1;
    private final Graph graph;

    public MultiSourceBFS(Graph graph) {
        this.graph = Objects.requireNonNull(graph, "Graph should not be null.");
    }

    public ResultInfo[] distanceFrom(int[] sources) {
        if (sources.length == 0) {
            throw new IllegalArgumentException("Source list cannot be empty.");
        }

        int vertices = this.graph.getVertexCount();
        ResultInfo[] result = new ResultInfo[vertices];
        Queue<Integer> queue = new ArrayDeque<>();

        for (int i = 0; i < vertices; i++) {
            result[i] = new ResultInfo(i, -1, i);
        }
        
        for (int source : sources) {
            this.graph.validateVertex(source);
            queue.offer(source);
            result[source].setDistance(0);
            result[source].setPredecessor(source);
        }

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

                queue.offer(neighbor);
            }
        }

        return result;
    }
}
