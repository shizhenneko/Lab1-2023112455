package lab1.service;

import lab1.graph.DirectedGraph;

import java.util.Map;
import java.util.StringJoiner;

public class GraphRenderer {
    public String render(DirectedGraph graph) {
        if (graph == null || graph.size() == 0) {
            return "(empty graph)";
        }

        StringJoiner joiner = new StringJoiner(System.lineSeparator());
        for (String word : graph.getWords()) {
            Map<String, Integer> outgoing = graph.getOutgoing(word);
            if (outgoing.isEmpty()) {
                joiner.add(word + " -> (no outgoing edges)");
                continue;
            }

            StringJoiner edgeJoiner = new StringJoiner(", ");
            for (Map.Entry<String, Integer> entry : outgoing.entrySet()) {
                edgeJoiner.add(entry.getKey() + "(" + entry.getValue() + ")");
            }
            joiner.add(word + " -> " + edgeJoiner);
        }
        return joiner.toString();
    }
}

