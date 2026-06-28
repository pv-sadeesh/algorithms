package main.java.algorithms.graph.traversal;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Queue;

import main.java.datastructures.Edge;
import main.java.datastructures.Graph;

public class BFS {
    private final Graph graph;

    public BFS(Graph graph) {
        this.graph = Objects.requireNonNull(graph, "Graph should not be null.");
    }

    public List<Integer> run() {
        final int vertexCount = this.graph.getVertexCount();
        final List<Integer> result = new ArrayList<>(vertexCount);
        final boolean[] visited = new boolean[vertexCount];
        
        for (int i = 0; i < vertexCount; i++) {
            if (!visited[i]) {
                bfs(i, visited, result);
            }
        }

        return result;
    }

    public List<Integer> run(int vertex) {
        this.graph.validateVertex(vertex);

        final int vertexCount = this.graph.getVertexCount();
        final List<Integer> result = new ArrayList<>(vertexCount);
        final boolean[] visited = new boolean[vertexCount];
        
        bfs(vertex, visited, result);
        
        return result;
    }

    private void bfs(int vertex, boolean[] visited, List<Integer> result) {
        final Queue<Integer> queue = new ArrayDeque<>();
        visited[vertex] = true;
        queue.offer(vertex);

        while (!queue.isEmpty()) {
            final int current = queue.poll();

            result.add(current);

            for (Edge edge : this.graph.getNeighbors(current)) {
                if (!visited[edge.to()]) {
                    visited[edge.to()] = true;
                    queue.offer(edge.to());
                }
            }
        }
    }
}
