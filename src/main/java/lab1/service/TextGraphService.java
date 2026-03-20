package lab1.service;

import lab1.graph.DirectedGraph;
import lab1.graph.GraphBuilder;
import lab1.util.TextNormalizer;

import java.util.List;

public class TextGraphService {
    private final GraphBuilder graphBuilder;

    public TextGraphService() {
        this(new GraphBuilder());
    }

    public TextGraphService(GraphBuilder graphBuilder) {
        this.graphBuilder = graphBuilder;
    }

    public List<String> extractWords(String text) {
        return TextNormalizer.normalizeToWords(text);
    }

    public DirectedGraph buildGraphFromText(String text) {
        return graphBuilder.build(extractWords(text));
    }
}

