package lab1.tests;

import lab1.app.TextGraphApplication;
import lab1.service.BridgeWordService;
import lab1.service.GraphRenderer;
import lab1.service.NewTextGenerator;
import lab1.service.PageRankService;
import lab1.service.RandomWalkService;
import lab1.service.ShortestPathService;
import lab1.service.TextGraphService;
import lab1.io.TextFileLoader;

import java.nio.file.Path;
import java.util.Random;

public class BridgeIntegrationTest implements TestCase {
    @Override
    public String name() {
        return "BridgeIntegrationTest";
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
                new RandomWalkService(new Random(0), Path.of("out", "bridge-random-walk.txt"))
        );
        application.loadGraph(Path.of("src", "test", "resources", "sample.txt"));

        Assert.equals(
                "The bridge words from \"new\" to \"and\" is: \"life\".",
                application.queryBridgeWords("new", "and"),
                "Application should delegate bridge queries correctly."
        );
        Assert.equals(
                "seek to explore strange new life and exciting synergies",
                application.generateNewText("Seek to explore new and exciting synergies"),
                "Application should generate new text from loaded graph."
        );
    }
}
