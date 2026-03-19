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

public class PageRankIntegrationTest implements TestCase {
    @Override
    public String name() {
        return "PageRankIntegrationTest";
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
                new RandomWalkService(new Random(0), Path.of("out", "pagerank-random-walk.txt"))
        );
        application.loadGraph(Path.of("src", "test", "resources", "sample.txt"));

        Double score = application.calPageRank("new");
        Assert.isTrue(score != null, "Application should expose PageRank results.");
        Assert.nearlyEquals(0.24, score, 0.05, "Application should compute stable PageRank values.");
    }
}
