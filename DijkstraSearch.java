package org.example;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;
public class DijkstraSearch<V> extends Search<V> {
    private Map<Vertex<V>, Double> distTo;
    public DijkstraSearch(WeightedGraph<V> graph, Vertex<V> source) {
        super(source);
        this.distTo = new HashMap<>();
        for (Vertex<V> v : graph.getMap().keySet()) {
            distTo.put(v, Double.MAX_VALUE);
        }
        distTo.put(source, 0.0);
        dijkstra(source);
    }
    private void dijkstra(Vertex<V> start) {
        PriorityQueue<Vertex<V>> pq = new PriorityQueue<>(
                (a, b) -> Double.compare(distTo.get(a), distTo.get(b))
        );
        pq.add(start);
        marked.put(start, true);
        while (!pq.isEmpty()) {
            Vertex<V> current = pq.poll();
            for (Map.Entry<Vertex<V>, Double> entry : current.getAdjacentVertices().entrySet()) {
                Vertex<V> neighbor = entry.getKey();
                double newDist = distTo.get(current) + entry.getValue();
                if (newDist < distTo.getOrDefault(neighbor, Double.MAX_VALUE)) {
                    distTo.put(neighbor, newDist);
                    edgeTo.put(neighbor, current);
                    marked.put(neighbor, true);
                    pq.add(neighbor);
                }
            }
        }
    }
    public double getDistanceTo(Vertex<V> v) {
        return distTo.getOrDefault(v, Double.MAX_VALUE);
    }
}