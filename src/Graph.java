// Using Adjacency List means Arraylist of Array

import java.util.*;
public class Graph {
    static class Edge {
        int src;
        int dest;
        int wt;

        Edge(int src, int dest, int wt) {
            this.src = src;
            this.dest = dest;
            this.wt = wt;
        }
    }

    public static void createGraph(ArrayList<Edge> graph[]) {
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<Edge>();
        }

        graph[0].add(new Edge(0,2,2));

        graph[1].add(new Edge(1,2,10));
        graph[1].add(new Edge(1,3,0));

        graph[2].add(new Edge(2,0,2));
        graph[2].add(new Edge(2,1,10));
        graph[2].add(new Edge(2,3,-1));

        graph[3].add(new Edge(3,1,0));
        graph[3].add(new Edge(3,2,-1));

    }
    public static void main(String[] args) {
        int V = 4;
        ArrayList<Edge> graph[] = new ArrayList[V];
        createGraph(graph);

        // print any vertex neighbors, here v = 2
        for (int i = 0; i < graph[2].size(); i++) {
            Edge e = graph[2].get(i);
            System.out.println(e.dest + " ," + e.wt);
        }
        System.out.println("kuldeep");

        for (int i = 0; i < V; i++) {
            System.out.print(i + " -> ");
            int k = 0;
            while (k != graph[i].size()) {
                Edge e = graph[i].get(k);
                System.out.print(e.dest + " ");
                k++;
            }
            System.out.println();
        }

    }
}
