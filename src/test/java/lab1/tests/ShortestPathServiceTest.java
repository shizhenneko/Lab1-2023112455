package lab1.tests;

import lab1.graph.DirectedGraph;
import lab1.service.ShortestPathService;
import lab1.service.TextGraphService;

public class ShortestPathServiceTest implements TestCase {
    @Override
    public String name() {
        return "ShortestPathServiceTest";
    }

    @Override
    public void run() {
        DirectedGraph graph = new TextGraphService().buildGraphFromText(
                "to explore strange new worlds to seek out new life and new civilizations"
        );
        ShortestPathService service = new ShortestPathService();
        String shortestPath = service.calculateShortestPath(graph, "to", "and");

        Assert.isTrue(
                shortestPath.equals("Shortest path from \"to\" to \"and\": to -> seek -> out -> new -> life -> and (length: 5)")
                        || shortestPath.equals("Shortest path from \"to\" to \"and\": to -> explore -> strange -> new -> life -> and (length: 5)"),
                "Shortest path should return one valid minimum-weight path."
        );
        Assert.equals(
                "No path from \"civilizations\" to \"to\".",
                service.calculateShortestPath(graph, "civilizations", "to"),
                "Shortest path should report unreachable nodes."
        );
    }
}
