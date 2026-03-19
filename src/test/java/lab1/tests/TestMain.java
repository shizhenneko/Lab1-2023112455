package lab1.tests;

import java.util.List;

public class TestMain {
    public static void main(String[] args) throws Exception {
        List<TestCase> tests = List.of(
                new TextNormalizerTest(),
                new GraphBuilderTest(),
                new GraphRendererTest(),
                new Stage1IntegrationTest()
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
