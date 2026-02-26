package itmo.st.lab1.task2;

import java.util.LinkedList;
import java.util.List;

public class BFS {

    public Integer[] bfs(Graph g, Integer startVertex) {
        boolean[] visited = new boolean[g.representation.size()];
        visited[startVertex] = true;

        LinkedList<Integer> bfsQueue = new LinkedList<>(List.of(startVertex));
        Integer[] visitOrder = new Integer[g.representation.size()];
        Integer i = 0;

        while (!bfsQueue.isEmpty()) {
            visitOrder[i++] = bfsQueue.getFirst();
            for (Integer v : g.representation.get(bfsQueue.getFirst())) {
                if (!visited[v]) {
                    visited[v] = true;
                    bfsQueue.add(v);
                }
            }
            bfsQueue.poll();
        }
        return visitOrder;
    }
}
