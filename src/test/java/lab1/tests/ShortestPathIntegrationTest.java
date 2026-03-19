package lab1.tests;

import lab1.app.TextGraphApplication;
import lab1.io.TextFileLoader;
import lab1.service.BridgeWordService;
import lab1.service.GraphRenderer;
import lab1.service.NewTextGenerator;
import lab1.service.PageRankService;
import lab1.service.RandomWalkService;
import lab1.service.ShortestPathService;
import lab1.service.TextGraphService;

import java.nio.file.Path;
import java.util.Random;

public class ShortestPathIntegrationTest implements TestCase {
    @Override
    public String name() {
        return "ShortestPathIntegrationTest";
    }

    @Override
    public void run() throws Exception {
        TextGraphApplication application = new TextGraphApplication(
                new TextGraphService(),
                new TextFileLoader(),
                new GraphRenderer(),
                new BridgeWordService(),
                new NewTextGenerator(new BridgeWordService(), new Random(0)),
                new ShortestPathService(),
                new PageRankService(),
                new RandomWalkService(new Random(0), Path.of("out", "shortest-random-walk.txt"))
        );
        application.loadGraph(Path.of("src", "test", "resources", "sample.txt"));

        String shortestPath = application.calcShortestPath("to", "and");
        Assert.isTrue(
                shortestPath.equals("Shortest path from \"to\" to \"and\": to -> seek -> out -> new -> life -> and (length: 5)")
                        || shortestPath.equals("Shortest path from \"to\" to \"and\": to -> explore -> strange -> new -> life -> and (length: 5)"),
                "Application should expose one valid shortest path."
        );
    }
}
