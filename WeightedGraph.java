package org.example;
import java.util.HashMap;
import java.util.Map;
public class WeightedGraph<V> {
    private Map<Vertex<V>, Boolean> map;
    private boolean undirected;
    public WeightedGraph(boolean undirected) {
        this.map = new HashMap<>();
        this.undirected = undirected;
    }
    public void addVertex(Vertex<V> vertex) {
        map.put(vertex, true);
    }
    public void addEdge(Vertex<V> source, Vertex<V> dest, double weight) {
        if (!map.containsKey(source)) addVertex(source);
        if (!map.containsKey(dest)) addVertex(dest);
        source.addAdjacentVertex(dest, weight);
        if (undirected) {
            dest.addAdjacentVertex(source, weight);
        }
    }
    public Map<Vertex<V>, Boolean> getMap() {
        return map;
    }
}