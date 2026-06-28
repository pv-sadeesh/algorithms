package main.java.datastructures;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Graph {
    private final int vertices;
    private final boolean undirected;
    private final List<Edge>[] adjList;
    private int edgeCount;

    public Graph(int vertices) {
        this(vertices, false);
    }

    @SuppressWarnings("unchecked")
    public Graph(int vertices, boolean undirected) {
        if (vertices <= 0) {
            throw new IllegalArgumentException("Vertex count must be greater than zero.");
        }

        this.vertices = vertices;
        this.undirected = undirected;
        this.adjList = new ArrayList[this.vertices];
        
        for (int i = 0; i < this.vertices; i++) {
            this.adjList[i] = new ArrayList<>();
        }
    }

    public int getVertexCount() {
        return this.vertices;
    }

    public int getEdgeCount() {
        return this.edgeCount;
    }

    public boolean isUndirected() {
        return this.undirected;
    }

    public List<Edge> getNeighbors(int vertex) {
        validateVertex(vertex);

        return Collections.unmodifiableList(this.adjList[vertex]);
    }

    public void addEdge(int from, int to, int weight) {
        validateVertex(from);
        validateVertex(to);

        this.adjList[from].add(new Edge(to, weight));
        this.edgeCount++;

        if (this.undirected) {
            this.adjList[to].add(new Edge(from, weight));
        }
    }

    public void addEdge(int from, int to) {
        addEdge(from, to, 1);
    }

    public void validateVertex(int vertex) {
        if (vertex < 0 || vertex >= this.vertices) {
            throw new IllegalArgumentException("Invalid vertex: " + vertex);
        }
    }

    public int degree(int vertex) {
        validateVertex(vertex);

        return this.adjList[vertex].size();
    }

    public boolean hasEdge(int from, int to) {
        validateVertex(from);
        validateVertex(to);

        for (Edge edge : this.adjList[from]) {
            if (edge.to() == to) {
                return true;
            }
        }

        return false;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();

        builder
            .append("Vertices: ").append(this.vertices).append(System.lineSeparator())
            .append("Edges: ").append(this.edgeCount).append(System.lineSeparator())
            .append("Undirected: ").append(this.undirected).append(System.lineSeparator());

        for (int i = 0; i < this.vertices; i++) {
            builder
                .append("\t")
                .append(i)
                .append(" >> ")
                .append(this.adjList[i])
                .append(System.lineSeparator());
        }

        return builder.toString();
    }
}
