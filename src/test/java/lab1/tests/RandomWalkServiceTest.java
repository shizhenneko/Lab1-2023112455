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
        RandomWalkService service = new RandomWalkService(new SequenceRandom(0, 0, 0, 0), output);

        String walk = service.walk(graph);

        Assert.equals("alpha beta gamma beta", walk, "Random walk should stop before appending the repeated edge target.");
        Assert.equals(walk, Files.readString(output), "Random walk should persist its output to disk.");

        DirectedGraph cycleGraph = new TextGraphService().buildGraphFromText("a b c a b c a");
        RandomWalkService cycleService = new RandomWalkService(new SequenceRandom(0, 0, 0, 0, 0, 0), Path.of("out", "cycle-random-walk.txt"));
        String cycleWalk = cycleService.walk(cycleGraph);
        Assert.equals("a b c a", cycleWalk, "Random walk should stop before traversing the first repeated edge.");
    }

    private static final class SequenceRandom extends Random {
        private final int[] values;
        private int index;

        private SequenceRandom(int... values) {
            this.values = values;
        }

        @Override
        public int nextInt(int bound) {
            int value = values[index % values.length];
            index++;
            return Math.floorMod(value, bound);
        }
    }
}
