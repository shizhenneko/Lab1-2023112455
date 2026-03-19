package lab1.tests;

import lab1.graph.DirectedGraph;
import lab1.service.RandomWalkService;
import lab1.service.TextGraphService;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Random;

public class RandomWalkServiceTest implements TestCase {
    @Override
    public String name() {
        return "RandomWalkServiceTest";
    }

    @Override
    public void run() throws Exception {
        DirectedGraph graph = new TextGraphService().buildGraphFromText("alpha beta gamma beta gamma");
        Path output = Path.of("out", "test-random-walk.txt");
        RandomWalkService service = new RandomWalkService(new Random(0), output);

        String walk = service.walk(graph);

        Assert.equals("alpha beta gamma beta gamma", walk, "Random walk should stop after the first repeated edge.");
        Assert.equals(walk, Files.readString(output), "Random walk should persist its output to disk.");
    }
}

