package main.java.datastructures;

public record Node(int vertex, int distance) 
    implements Comparable<Node> {
    
    @Override
    public int compareTo(Node other) {
        return Integer.compare(this.distance, other.distance);
    }
}
