package lab1.app;

import lab1.graph.DirectedGraph;
import lab1.io.TextFileLoader;
import lab1.service.BridgeWordService;
import lab1.service.GraphRenderer;
import lab1.service.NewTextGenerator;
import lab1.service.PageRankService;
import lab1.service.ShortestPathService;
import lab1.service.TextGraphService;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Random;
import java.util.Scanner;

public class TextGraphApplication {
    private final TextGraphService graphService;
    private final TextFileLoader fileLoader;
    private final GraphRenderer graphRenderer;
    private final BridgeWordService bridgeWordService;
    private final NewTextGenerator newTextGenerator;
    private final ShortestPathService shortestPathService;
    private final PageRankService pageRankService;
    private DirectedGraph graph;

    public TextGraphApplication() {
        this(
                new TextGraphService(),
                new TextFileLoader(),
                new GraphRenderer(),
                new BridgeWordService(),
                new NewTextGenerator(new BridgeWordService(), new Random()),
                new ShortestPathService(),
                new PageRankService()
        );
    }

    public TextGraphApplication(
            TextGraphService graphService,
            TextFileLoader fileLoader,
            GraphRenderer graphRenderer,
            BridgeWordService bridgeWordService,
            NewTextGenerator newTextGenerator,
            ShortestPathService shortestPathService,
            PageRankService pageRankService
    ) {
        this.graphService = graphService;
        this.fileLoader = fileLoader;
        this.graphRenderer = graphRenderer;
        this.bridgeWordService = bridgeWordService;
        this.newTextGenerator = newTextGenerator;
        this.shortestPathService = shortestPathService;
        this.pageRankService = pageRankService;
    }

    public static void main(String[] args) {
        TextGraphApplication application = new TextGraphApplication();
        try {
            Path inputPath = args.length > 0 ? Path.of(args[0]) : promptInputPath();
            application.loadGraph(inputPath);
            System.out.println("Graph loaded successfully.");
            System.out.println("Words: " + application.getGraph().size());
            System.out.println("Edges: " + application.getGraph().edgeCount());
            application.showDirectedGraph(application.getGraph());
        } catch (IOException exception) {
            System.err.println("Failed to read input file: " + exception.getMessage());
        }
    }

    private static Path promptInputPath() {
        System.out.print("Enter input file path: ");
        try (Scanner scanner = new Scanner(System.in)) {
            return Path.of(scanner.nextLine().trim());
        }
    }

    public void loadGraph(Path path) throws IOException {
        graph = graphService.buildGraphFromText(fileLoader.load(path));
    }

    public DirectedGraph getGraph() {
        return graph;
    }

    public void showDirectedGraph(DirectedGraph directedGraph) {
        System.out.println(graphRenderer.render(directedGraph));
    }

    public String queryBridgeWords(String word1, String word2) {
        return bridgeWordService.queryBridgeWords(graph, word1, word2);
    }

    public String generateNewText(String inputText) {
        return newTextGenerator.generate(graph, inputText);
    }

    public String calcShortestPath(String word1, String word2) {
        return shortestPathService.calculateShortestPath(graph, word1, word2);
    }

    public Double calPageRank(String word) {
        return pageRankService.calculatePageRank(graph, word);
    }

    public String randomWalk() {
        throw new UnsupportedOperationException("Stage 7 not implemented yet.");
    }
}
