package main.java.algorithms.graph.mst;

public class UnionFindBySize {
    private final int vertices;
    private final int[] parents;
    private final int[] sizes;

    private int components;
    
    public UnionFindBySize(int vertices) {
        if (vertices <= 0) {
            throw new IllegalArgumentException("Invalid value: vertices must be greater than zero.");
        }

        this.components = vertices;
        this.vertices = vertices;
        this.parents = new int[vertices];
        this.sizes = new int[vertices];

        for (int i = 0; i < vertices; i++) {
            this.parents[i] = i;
            this.sizes[i] = 1;
        }
    }

    public int getVertexCount() {
        return this.vertices;
    }

    public int getComponentCount() {
        return this.components;
    }

    public int sizeOf(int vertex) {
        int root = findParent(vertex);

        return this.sizes[root];
    }

    public boolean union(int x, int y) {
        int xParent = findParent(x);
        int yParent = findParent(y);

        if (xParent == yParent) {
            return false;
        }

        if (this.sizes[xParent] < this.sizes[yParent]) {
            this.parents[xParent] = yParent;
            this.sizes[yParent] += this.sizes[xParent];
        } else {
            this.parents[yParent] = xParent;
            this.sizes[xParent] += this.sizes[yParent];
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
