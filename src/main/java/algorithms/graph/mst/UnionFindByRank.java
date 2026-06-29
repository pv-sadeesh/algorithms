package main.java.algorithms.graph.mst;

public class UnionFindByRank {
    private final int vertices;
    private final int[] parents;
    private final int[] ranks;

    private int components;

    public UnionFindByRank(int vertices) {
        if (vertices <= 0) {
            throw new IllegalArgumentException("Invalid value: vertices must be greater than zero.");
        }

        this.components = vertices;
        this.vertices = vertices;
        this.parents = new int[vertices];
        this.ranks = new int[vertices];

        for (int i = 0; i < vertices; i++) {
            this.parents[i] = i;
        }
    }

    public int getVertexCount() {
        return this.vertices;
    }

    public int getComponentCount() {
        return this.components;
    }

    public boolean union(int x, int y) {
        int xParent = findParent(x);
        int yParent = findParent(y);

        if (xParent == yParent) {
            return false;
        }

        if (this.ranks[xParent] < this.ranks[yParent]) {
            this.parents[xParent] = yParent;
        } else {
            this.parents[yParent] = xParent;
            
            if (this.ranks[xParent] == this.ranks[yParent]) {
                this.ranks[xParent]++;
            }
        }

        this.components--;
        return true;
    }

    public boolean isConnected(int x, int y) {
        return findParent(x) == findParent(y);
    }

    public int findParent(int vertex) {
        validateVertex(vertex);

        return findParentInternal(vertex);
    }

    private int findParentInternal(int vertex) {
        if (this.parents[vertex] != vertex) {
            this.parents[vertex] = findParentInternal(this.parents[vertex]);
        }

        return this.parents[vertex];
    }

    private void validateVertex(int vertex) {
        if (vertex < 0 || vertex >= this.vertices) {
            throw new IllegalArgumentException("Invalid vertex: " + vertex);
        }
    }
}
