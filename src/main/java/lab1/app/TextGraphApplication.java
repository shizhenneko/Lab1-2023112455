package lab1.app;

import lab1.graph.DirectedGraph;
import lab1.io.TextFileLoader;
import lab1.service.BridgeWordService;
import lab1.service.GraphRenderer;
import lab1.service.NewTextGenerator;
import lab1.service.PageRankService;
import lab1.service.RandomWalkService;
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
    private final RandomWalkService randomWalkService;
    private DirectedGraph graph;

    public TextGraphApplication() {
        this(
                new TextGraphService(),
                new TextFileLoader(),
                new GraphRenderer(),
                new BridgeWordService(),
                new NewTextGenerator(new BridgeWordService(), new Random()),
                new ShortestPathService(),
                new PageRankService(),
                new RandomWalkService(new Random(), Path.of("out", "random-walk.txt"))
        );
    }

    public TextGraphApplication(
            TextGraphService graphService,
            TextFileLoader fileLoader,
            GraphRenderer graphRenderer,
            BridgeWordService bridgeWordService,
            NewTextGenerator newTextGenerator,
            ShortestPathService shortestPathService,
            PageRankService pageRankService,
            RandomWalkService randomWalkService
    ) {
        this.graphService = graphService;
        this.fileLoader = fileLoader;
        this.graphRenderer = graphRenderer;
        this.bridgeWordService = bridgeWordService;
        this.newTextGenerator = newTextGenerator;
        this.shortestPathService = shortestPathService;
        this.pageRankService = pageRankService;
        this.randomWalkService = randomWalkService;
    }

    public static void main(String[] args) {
        TextGraphApplication application = new TextGraphApplication();
        try {
            Scanner scanner = new Scanner(System.in);
            Path inputPath = args.length > 0 ? Path.of(args[0]) : promptInputPath(scanner);
            application.loadGraph(inputPath);
            System.out.println("Graph loaded successfully.");
            System.out.println("Words: " + application.getGraph().size());
            System.out.println("Edges: " + application.getGraph().edgeCount());
            application.runMenu(scanner);
        } catch (IOException exception) {
            System.err.println("Failed to read input file: " + exception.getMessage());
        }
    }

    private static Path promptInputPath(Scanner scanner) {
        System.out.print("Enter input file path: ");
        return Path.of(scanner.nextLine().trim());
    }

    public void loadGraph(Path path) throws IOException {
        graph = graphService.buildGraphFromText(fileLoader.load(path));
    }

    public DirectedGraph getGraph() {
        return graph;
    }

    public void showDirectedGraph(DirectedGraph directedGraph) {
        Path imagePath = graphRenderer.render(directedGraph);
        System.out.println("Directed graph image saved to: " + imagePath);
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
        return randomWalkService.walk(graph);
    }

    private void runMenu(Scanner scanner) {
        while (true) {
            System.out.println();
            System.out.println("1. Show directed graph");
            System.out.println("2. Query bridge words");
            System.out.println("3. Generate new text");
            System.out.println("4. Calculate shortest path");
            System.out.println("5. Calculate PageRank");
            System.out.println("6. Random walk");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            String option = scanner.nextLine().trim();
            switch (option) {
                case "1" -> showDirectedGraph(graph);
                case "2" -> {
                    System.out.print("Enter word1: ");
                    String word1 = scanner.nextLine();
                    System.out.print("Enter word2: ");
                    String word2 = scanner.nextLine();
                    System.out.println(queryBridgeWords(word1, word2));
                }
                case "3" -> {
                    System.out.print("Enter new text: ");
                    System.out.println(generateNewText(scanner.nextLine()));
                }
                case "4" -> {
                    System.out.print("Enter word1: ");
                    String word1 = scanner.nextLine();
                    System.out.print("Enter word2: ");
                    String word2 = scanner.nextLine();
                    System.out.println(calcShortestPath(word1, word2));
                }
                case "5" -> {
                    System.out.print("Enter word: ");
                    String word = scanner.nextLine();
                    Double score = calPageRank(word);
                    System.out.println(score == null ? "Word not found in graph." : "PageRank(" + word + ") = " + score);
                }
                case "6" -> {
                    String walk = randomWalk();
                    System.out.println(walk);
                    System.out.println("Saved to out/random-walk.txt");
                }
                case "0" -> {
                    return;
                }
                default -> System.out.println("Unknown option.");
            }
        }
    }
}
