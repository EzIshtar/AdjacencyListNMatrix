package org.example;

import java.util.ArrayList;
import java.util.List;

public class AdjacencyList {
    List<List<Integer>> adjacencyList = new ArrayList<>();

    public AdjacencyList() {
        for(int i = 0; i < 4; i++) {
            adjacencyList.add(new ArrayList<>());
        }
    }
    public void setEdge(int u, int v) {
        adjacencyList.get(u-1).add(v-1);
    }

    public void viewList() {
        for(int i = 0; i < adjacencyList.size(); i++) {
            System.out.print(i+1 +" --> ");
            for(int list: adjacencyList.get(i)) {
                System.out.print(list+1 + " " );
            }
            System.out.println();
        }
    }
}
