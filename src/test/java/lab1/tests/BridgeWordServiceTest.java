package lab1.tests;

import lab1.graph.DirectedGraph;
import lab1.service.BridgeWordService;
import lab1.service.TextGraphService;

public class BridgeWordServiceTest implements TestCase {
    @Override
    public String name() {
        return "BridgeWordServiceTest";
    }

    @Override
    public void run() {
        DirectedGraph graph = new TextGraphService().buildGraphFromText(
                "To explore strange new worlds. To seek out new life and new civilizations."
        );
        BridgeWordService service = new BridgeWordService();

        Assert.equals(
                "The bridge words from \"explore\" to \"new\" is: \"strange\".",
                service.queryBridgeWords(graph, "explore", "new"),
                "Bridge word query should report the intermediate node."
        );
        Assert.equals(
                "No bridge words from \"to\" to \"explore\"!",
                service.queryBridgeWords(graph, "to", "explore"),
                "Bridge word query should handle missing bridges."
        );
        Assert.equals(
                "No \"exciting\" in the graph!",
                service.queryBridgeWords(graph, "exciting", "new"),
                "Bridge word query should report missing words."
        );
    }
}

