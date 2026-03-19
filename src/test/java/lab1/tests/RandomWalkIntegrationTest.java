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

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Random;

public class RandomWalkIntegrationTest implements TestCase {
    @Override
    public String name() {
        return "RandomWalkIntegrationTest";
    }

    @Override
    public void run() throws Exception {
        Path output = Path.of("out", "integration-random-walk.txt");
        TextGraphApplication application = new TextGraphApplication(
                new TextGraphService(),
                new TextFileLoader(),
                new GraphRenderer(),
                new BridgeWordService(),
                new NewTextGenerator(new BridgeWordService(), new Random(0)),
                new ShortestPathService(),
                new PageRankService(),
                new RandomWalkService(new Random(0), output)
        );
        application.loadGraph(Path.of("src", "test", "resources", "sample.txt"));

        String walk = application.randomWalk();
        Assert.isTrue(!walk.isBlank(), "Application should expose random walk output.");
        Assert.equals(walk, Files.readString(output), "Application random walk should also write to disk.");
    }
}

