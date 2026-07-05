package main.java.algorithms.graph.shortestpath;

public class ResultInfo {
    private final int vertex;
    private int distance = Integer.MAX_VALUE;
    private int predecessor = -1;

    public ResultInfo(int vertex) {
        this.vertex = vertex;
    }

    public ResultInfo(int vertex, int distance, int predecessor) { 
        this.vertex = vertex;
        this.distance = distance;
        this.predecessor = predecessor;
    }

    public int getVertex() {
        return this.vertex;
    }

    public int getDistance() {
        return this.distance;
    }

    public void setDistance(int distance) {
        this.distance = distance;
    }

    public int getPredecessor() {
        return this.predecessor;
    }

    public void setPredecessor(int predecessor) {
        this.predecessor = predecessor;
    }

    @Override
    public String toString() {
        return "ResultInfo { " +
            "vertex=" + vertex +
            ", distance=" + distance +
            ", predecessor=" + predecessor +
            " }";
    }
}
