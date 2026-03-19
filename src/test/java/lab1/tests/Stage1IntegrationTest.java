package lab1.tests;

import lab1.app.TextGraphApplication;

import java.nio.file.Path;

public class Stage1IntegrationTest implements TestCase {
    @Override
    public String name() {
        return "Stage1IntegrationTest";
    }

    @Override
    public void run() throws Exception {
        TextGraphApplication application = new TextGraphApplication();
        application.loadGraph(Path.of("src", "test", "resources", "sample.txt"));
        Assert.equals(10, application.getGraph().size(), "Sample graph should load all unique words.");
        Assert.equals(12, application.getGraph().edgeCount(), "Sample graph should contain all distinct edges.");
        Assert.equals(1, application.getGraph().getWeight("worlds", "to"), "Cross-line adjacency should be preserved as spaces.");
    }
}

