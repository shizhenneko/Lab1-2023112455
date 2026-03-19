package lab1.tests;

import lab1.graph.DirectedGraph;
import lab1.service.TextGraphService;

public class GraphBuilderTest implements TestCase {
    @Override
    public String name() {
        return "GraphBuilderTest";
    }

    @Override
    public void run() {
        DirectedGraph graph = new TextGraphService().buildGraphFromText("To explore strange new worlds. To explore strange new life.");
        Assert.isTrue(graph.containsWord("to"), "Graph should contain word 'to'.");
        Assert.equals(2, graph.getWeight("to", "explore"), "Edge weight to->explore should accumulate.");
        Assert.equals(2, graph.getWeight("explore", "strange"), "Edge weight explore->strange should accumulate.");
        Assert.equals(1, graph.getWeight("new", "worlds"), "Edge weight new->worlds should exist once.");
        Assert.equals(1, graph.getWeight("new", "life"), "Edge weight new->life should exist once.");
    }
}

