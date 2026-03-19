package lab1.tests;

import lab1.graph.DirectedGraph;
import lab1.service.BridgeWordService;
import lab1.service.NewTextGenerator;
import lab1.service.TextGraphService;

import java.util.Random;

public class NewTextGeneratorTest implements TestCase {
    @Override
    public String name() {
        return "NewTextGeneratorTest";
    }

    @Override
    public void run() {
        DirectedGraph graph = new TextGraphService().buildGraphFromText(
                "To explore strange new worlds. To seek out new life and new civilizations."
        );
        NewTextGenerator generator = new NewTextGenerator(new BridgeWordService(), new Random(0));

        Assert.equals(
                "seek to explore strange new life and exciting synergies",
                generator.generate(graph, "Seek to explore new and exciting synergies"),
                "Generator should insert bridge words between adjacent pairs."
        );
    }
}

