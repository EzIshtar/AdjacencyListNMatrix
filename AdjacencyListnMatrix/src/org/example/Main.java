package org.example;

public class Main {
    static void main() {
        AdjacencyMatrix matrix = new AdjacencyMatrix();

        matrix.setEdge(1,2);
        matrix.setEdge(1,3);
        matrix.setEdge(1,4);
        matrix.setEdge(2,1);
        matrix.setEdge(2,3);
        matrix.setEdge(2,4);
        matrix.setEdge(3,1);
        matrix.setEdge(3,2);
        matrix.setEdge(3,4);
        matrix.setEdge(4,1);
        matrix.setEdge(4,2);
        matrix.setEdge(4,3);

        System.out.println("Adjacency Matrix Representation: ");

        matrix.viewMatrix();

        AdjacencyList list = new AdjacencyList();

        list.setEdge(1,2);
        list.setEdge(1,3);
        list.setEdge(1,4);
        list.setEdge(2,1);
        list.setEdge(2,3);
        list.setEdge(2,4);
        list.setEdge(3,1);
        list.setEdge(3,2);
        list.setEdge(3,4);
        list.setEdge(4,1);
        list.setEdge(4,2);
        list.setEdge(4,3);

        System.out.println("\nAdjacency List Representation: ");
        list.viewList();
    }
}
