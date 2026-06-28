package main.java.algorithms.graph.traversal;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Objects;

import main.java.datastructures.Edge;
import main.java.datastructures.Graph;

public class DFS {
    public enum DFSType {
        RECURSIVE,
        ITERATIVE
    }

    private final Graph graph;

    public DFS(Graph graph) {
        this.graph = Objects.requireNonNull(graph, "Graph should not be null.");
    }

    public List<Integer> run(DFSType dfsType) {
        final int vertexCount = this.graph.getVertexCount();
        final List<Integer> result = new ArrayList<>(vertexCount);
        final boolean[] visited = new boolean[vertexCount];

        for (int i = 0; i < vertexCount; i++) {
            if (!visited[i]) {
                if (dfsType == DFSType.RECURSIVE) {
                    dfsRecursive(i, visited, result);
                } else {
                    dfs(i, visited, result);
                }
            }
        }

        return result;
    }

    public List<Integer> run(int vertex, DFSType dfsType) {
        this.graph.validateVertex(vertex);

        final int vertexCount = this.graph.getVertexCount();
        final List<Integer> result = new ArrayList<>(vertexCount);
        final boolean[] visited = new boolean[vertexCount];

        if (dfsType == DFSType.RECURSIVE) {
            dfsRecursive(vertex, visited, result);
        } else {
            dfs(vertex, visited, result);
        }
        
        return result;
    }

    private void dfs(int vertex, boolean[] visited, List<Integer> result) {
        final Deque<Integer> stack = new ArrayDeque<>();
        visited[vertex] = true;
        stack.push(vertex);

        while (!stack.isEmpty()) {
            final int current = stack.pop();

            result.add(current);

            final List<Edge> neighbors = this.graph.getNeighbors(current);
            // Push neighbors in reverse order to match recursive DFS traversal order
            for (int i = neighbors.size() - 1; i >= 0; i--) {
                final int node = neighbors.get(i).to();
                if (!visited[node]) {
                    visited[node] = true;
                    stack.push(node);
                }
            }
        }
    }

    private void dfsRecursive(int vertex, boolean[] visited, List<Integer> result) {
        visited[vertex] = true;
        result.add(vertex);

        for (Edge edge : this.graph.getNeighbors(vertex)) {
            final int node = edge.to();

            if (!visited[node]) {
                dfsRecursive(node, visited, result);
            }
        }
    }
}
