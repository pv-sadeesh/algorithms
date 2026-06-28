package main.java.datastructures;

public record Edge(int to, int weight) {
    public Edge(int to) {
        this(to, 1);
    }
}
