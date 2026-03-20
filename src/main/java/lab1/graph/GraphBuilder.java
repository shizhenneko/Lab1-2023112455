package lab1.graph;

import java.util.List;

public class GraphBuilder {
    public DirectedGraph build(List<String> words) {
        DirectedGraph graph = new DirectedGraph();
        if (words == null || words.isEmpty()) {
            return graph;
        }

        for (String word : words) {
            graph.addNode(word);
        }
        for (int index = 0; index < words.size() - 1; index++) {
            graph.addEdge(words.get(index), words.get(index + 1));
        }
        return graph;
    }
}

