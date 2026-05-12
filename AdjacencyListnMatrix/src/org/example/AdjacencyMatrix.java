package org.example;

public class AdjacencyMatrix {
    int[][] adjacencyMatrix = new int[4][4];

    public AdjacencyMatrix() {
        for(int i = 0; i < adjacencyMatrix.length; i++) {
            for(int j = 0; j < adjacencyMatrix.length; j++) {
                adjacencyMatrix[i][j] = 0;
            }
        }
    }

    public void setEdge(int u, int v) {

        adjacencyMatrix[u-1][v-1] = 1;
        adjacencyMatrix[v-1][u-1] = 1;
    }

    public void viewMatrix() {
        for(int i = 0; i < adjacencyMatrix.length; i++) {
            for(int j = 0; j < adjacencyMatrix.length; j++) {
                System.out.print(adjacencyMatrix[i][j] + " ");
            }
            System.out.println();
        }
    }
}
