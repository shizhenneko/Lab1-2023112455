package lab1.tests;

import java.util.List;

public class TestMain {
    public static void main(String[] args) throws Exception {
        List<TestCase> tests = List.of(
                new TextNormalizerTest(),
                new GraphBuilderTest(),
                new GraphRendererTest(),
                new Stage1IntegrationTest(),
                new BridgeWordServiceTest(),
                new NewTextGeneratorTest(),
                new BridgeIntegrationTest(),
                new ShortestPathServiceTest(),
                new ShortestPathIntegrationTest(),
                new PageRankServiceTest(),
                new PageRankIntegrationTest(),
                new RandomWalkServiceTest(),
                new RandomWalkIntegrationTest()
        );

        int passed = 0;
        for (TestCase test : tests) {
            test.run();
            System.out.println("[PASS] " + test.name());
            passed++;
        }
        System.out.println("Passed " + passed + " tests.");
    }
}
