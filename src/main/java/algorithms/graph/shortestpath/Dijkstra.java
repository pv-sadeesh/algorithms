package main.java.algorithms.graph.shortestpath;

import java.util.Objects;
import java.util.PriorityQueue;
import java.util.Queue;

import main.java.datastructures.Edge;
import main.java.datastructures.Graph;

/**
 * Computes shortest paths from a source vertex using Dijkstra's algorithm.
 *
 * Edge weights must be non-negative.
 *
 * Time Complexity:
 * O((V + E) log V)
 *
 * Space Complexity:
 * O(V)
 */
public class Dijkstra {
    private final Graph graph;
    
    public Dijkstra(Graph graph) {
        this.graph = Objects.requireNonNull(graph, "Graph should not be null.");
    }

    public ResultInfo[] distanceFrom(int source) {
        this.graph.validateVertex(source);

        int vertices = this.graph.getVertexCount();
        ResultInfo[] result = new ResultInfo[vertices];

        for (int i = 0; i < vertices; i++) {
            result[i] = new ResultInfo(i, Integer.MAX_VALUE, i);
        }
        
        Queue<Node> queue = new PriorityQueue<>();
        queue.offer(new Node(source, 0));
        result[source].setDistance(0);
        result[source].setPredecessor(source);

        while (!queue.isEmpty()) {
            Node node = queue.poll();
            int current = node.vertex;
            int currentDistance = result[current].getDistance();

            if (currentDistance != node.distance) {
                continue;
            }

            // If implementing distanceTo(source, destination),
            // terminate when the destination is removed from the deque.
            // At that point its shortest distance is finalized.

            for (Edge edge : this.graph.getNeighbors(current)) {
                int neighbor = edge.to();
                int weight = edge.weight();
                
                if (weight < 0) {
                    throw new IllegalArgumentException(
                        "Dijkstra requires non-negative edge weights. Found weight "
                            + weight + " for edge "
                            + current + " -> " + neighbor
                    );
                }

                int newDistance = currentDistance + weight;

                if (result[neighbor].getDistance() > newDistance) {
                    result[neighbor].setDistance(newDistance);
                    result[neighbor].setPredecessor(current);

                    queue.offer(new Node(neighbor, newDistance));
                }
            }
        }

        return result;
    }

    private static record Node(int vertex, int distance) 
        implements Comparable<Node> {
        
        @Override
        public int compareTo(Node other) {
            return Integer.compare(this.distance, other.distance);
        }
    }
}
