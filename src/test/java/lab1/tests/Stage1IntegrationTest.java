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

public class Stage1IntegrationTest implements TestCase {
    @Override
    public String name() {
        return "Stage1IntegrationTest";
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
                new RandomWalkService(new Random(0), Path.of("out", "stage1-random-walk.txt"))
        );
        application.loadGraph(Path.of("src", "test", "resources", "sample.txt"));
        Assert.equals(10, application.getGraph().size(), "Sample graph should load all unique words.");
        Assert.equals(12, application.getGraph().edgeCount(), "Sample graph should contain all distinct edges.");
        Assert.equals(1, application.getGraph().getWeight("worlds", "to"), "Cross-line adjacency should be preserved as spaces.");
    }
}
