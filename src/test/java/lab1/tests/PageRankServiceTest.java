package lab1.tests;

import lab1.graph.DirectedGraph;
import lab1.service.PageRankService;
import lab1.service.TextGraphService;

public class PageRankServiceTest implements TestCase {
    @Override
    public String name() {
        return "PageRankServiceTest";
    }

    @Override
    public void run() {
        DirectedGraph graph = new TextGraphService().buildGraphFromText(
                "to explore strange new worlds to seek out new life and new civilizations"
        );
        PageRankService service = new PageRankService();

        Double newScore = service.calculatePageRank(graph, "new");
        Assert.isTrue(newScore != null, "PageRank should be available for graph nodes.");
        Assert.nearlyEquals(0.24, newScore, 0.05, "PageRank for 'new' should be close to the manual's example.");
        Assert.isTrue(service.calculatePageRank(graph, "missing") == null, "Missing words should return null.");
    }
}

