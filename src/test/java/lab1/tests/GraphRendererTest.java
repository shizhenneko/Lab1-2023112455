package lab1.tests;

import lab1.graph.DirectedGraph;
import lab1.service.GraphRenderer;
import lab1.service.TextGraphService;

public class GraphRendererTest implements TestCase {
    @Override
    public String name() {
        return "GraphRendererTest";
    }

    @Override
    public void run() {
        DirectedGraph graph = new TextGraphService().buildGraphFromText("To explore strange new worlds. To seek out new life.");
        String rendered = new GraphRenderer().render(graph);

        Assert.isTrue(rendered.contains("to -> explore(1), seek(1)"), "Rendered graph should list outgoing weighted edges.");
        Assert.isTrue(rendered.contains("life -> (no outgoing edges)"), "Rendered graph should show terminal nodes.");
    }
}

