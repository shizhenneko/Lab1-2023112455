package lab1.app;

import lab1.graph.DirectedGraph;
import lab1.io.TextFileLoader;
import lab1.service.TextGraphService;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Scanner;

public class TextGraphApplication {
    private final TextGraphService graphService;
    private final TextFileLoader fileLoader;
    private DirectedGraph graph;

    public TextGraphApplication() {
        this(new TextGraphService(), new TextFileLoader());
    }

    public TextGraphApplication(TextGraphService graphService, TextFileLoader fileLoader) {
        this.graphService = graphService;
        this.fileLoader = fileLoader;
    }

    public static void main(String[] args) {
        TextGraphApplication application = new TextGraphApplication();
        try {
            Path inputPath = args.length > 0 ? Path.of(args[0]) : promptInputPath();
            application.loadGraph(inputPath);
            System.out.println("Graph loaded successfully.");
            System.out.println("Words: " + application.getGraph().size());
            System.out.println("Edges: " + application.getGraph().edgeCount());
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
        throw new UnsupportedOperationException("Stage 2 not implemented yet.");
    }

    public String queryBridgeWords(String word1, String word2) {
        throw new UnsupportedOperationException("Stage 3 not implemented yet.");
    }

    public String generateNewText(String inputText) {
        throw new UnsupportedOperationException("Stage 4 not implemented yet.");
    }

    public String calcShortestPath(String word1, String word2) {
        throw new UnsupportedOperationException("Stage 5 not implemented yet.");
    }

    public Double calPageRank(String word) {
        throw new UnsupportedOperationException("Stage 6 not implemented yet.");
    }

    public String randomWalk() {
        throw new UnsupportedOperationException("Stage 7 not implemented yet.");
    }
}

