package org.example;
import java.util.List;
public class Main{
    public static void main(String[] args){
        WeightedGraph<String> graph=new WeightedGraph<>(true);
        Vertex<String> almaty=new Vertex<>("Almaty");
        Vertex<String> astana=new Vertex<>("Astana");
        Vertex<String> shymkent=new Vertex<>("Shymkent");
        Vertex<String> aktobe=new Vertex<>("Aktobe");
        Vertex<String> atyrau=new Vertex<>("Atyrau");
        Vertex<String> karaganda=new Vertex<>("Karaganda");
        Vertex<String> taraz=new Vertex<>("Taraz");
        Vertex<String> oskemen=new Vertex<>("Oskemen");
        graph.addEdge(almaty,astana,1200);
        graph.addEdge(almaty,shymkent,700);
        graph.addEdge(almaty,taraz,450);
        graph.addEdge(astana,karaganda,200);
        graph.addEdge(astana,aktobe,1400);
        graph.addEdge(karaganda,oskemen,900);
        graph.addEdge(shymkent,taraz,120);
        graph.addEdge(aktobe,atyrau,600);
        graph.addEdge(oskemen,atyrau,1800);
        System.out.println("=== BFS: Almaty -> Atyrau ===");
        BreadthFirstSearch<String> bfs=new BreadthFirstSearch<>(graph,almaty);
        List<Vertex<String>> bfsPath=bfs.pathTo(atyrau);
        if(bfsPath!=null){
            for(Vertex<String> v:bfsPath){
                System.out.print(v+" ");
            }
            System.out.println();
        }
        System.out.println("=== Dijkstra: Almaty -> Atyrau ===");
        DijkstraSearch<String> dijkstra=new DijkstraSearch<>(graph,almaty);
        List<Vertex<String>> dijkstraPath=dijkstra.pathTo(atyrau);
        if(dijkstraPath!=null){
            for(Vertex<String> v:dijkstraPath){
                System.out.print(v+" ");
            }
            System.out.println();
        }
        System.out.println("Distance: "+dijkstra.getDistanceTo(atyrau));
    }
}