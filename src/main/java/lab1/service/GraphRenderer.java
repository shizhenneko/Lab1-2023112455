package lab1.service;

import lab1.graph.DirectedGraph;

import javax.imageio.ImageIO;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class GraphRenderer {
    private static final int WIDTH = 1400;
    private static final int HEIGHT = 1000;
    private static final int NODE_RADIUS = 38;
    private static final int LAYOUT_RADIUS = 340;
    private static final Color BACKGROUND = new Color(248, 250, 252);
    private static final Color EDGE_COLOR = new Color(71, 85, 105);
    private static final Color NODE_FILL = new Color(255, 255, 255);
    private static final Color NODE_BORDER = new Color(15, 23, 42);
    private static final Color LABEL_COLOR = new Color(15, 23, 42);

    private final Path outputPath;

    public GraphRenderer() {
        this(Path.of("out", "directed-graph.png"));
    }

    public GraphRenderer(Path outputPath) {
        this.outputPath = outputPath;
    }

    public Path render(DirectedGraph graph) {
        if (graph == null || graph.size() == 0) {
            throw new IllegalArgumentException("Graph is empty.");
        }

        try {
            if (outputPath.getParent() != null) {
                Files.createDirectories(outputPath.getParent());
            }
            BufferedImage image = new BufferedImage(WIDTH, HEIGHT, BufferedImage.TYPE_INT_ARGB);
            Graphics2D graphics = image.createGraphics();
            configureGraphics(graphics);
            graphics.setColor(BACKGROUND);
            graphics.fillRect(0, 0, WIDTH, HEIGHT);

            Map<String, NodePosition> positions = layout(graph);
            drawEdges(graphics, graph, positions);
            drawNodes(graphics, positions);
            graphics.dispose();

            ImageIO.write(image, "png", outputPath.toFile());
            return outputPath;
        } catch (IOException exception) {
            throw new IllegalStateException("Failed to render graph image.", exception);
        }
    }

    private void configureGraphics(Graphics2D graphics) {
        graphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        graphics.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        graphics.setStroke(new BasicStroke(2.0f));
        graphics.setFont(new Font("SansSerif", Font.PLAIN, 18));
    }

    private Map<String, NodePosition> layout(DirectedGraph graph) {
        List<String> words = new ArrayList<>(graph.getWords());
        Map<String, NodePosition> positions = new LinkedHashMap<>();
        double centerX = WIDTH / 2.0;
        double centerY = HEIGHT / 2.0;

        if (words.size() == 1) {
            positions.put(words.getFirst(), new NodePosition(centerX, centerY));
            return positions;
        }

        for (int index = 0; index < words.size(); index++) {
            double angle = (-Math.PI / 2.0) + (2 * Math.PI * index / words.size());
            double x = centerX + LAYOUT_RADIUS * Math.cos(angle);
            double y = centerY + LAYOUT_RADIUS * Math.sin(angle);
            positions.put(words.get(index), new NodePosition(x, y));
        }
        return positions;
    }

    private void drawEdges(Graphics2D graphics, DirectedGraph graph, Map<String, NodePosition> positions) {
        for (String source : graph.getWords()) {
            NodePosition from = positions.get(source);
            for (Map.Entry<String, Integer> entry : graph.getOutgoing(source).entrySet()) {
                NodePosition to = positions.get(entry.getKey());
                if (source.equals(entry.getKey())) {
                    drawSelfLoop(graphics, from, entry.getValue());
                } else {
                    drawArrow(graphics, from, to, entry.getValue());
                }
            }
        }
    }

    private void drawArrow(Graphics2D graphics, NodePosition from, NodePosition to, int weight) {
        double dx = to.x() - from.x();
        double dy = to.y() - from.y();
        double distance = Math.hypot(dx, dy);
        double ux = dx / distance;
        double uy = dy / distance;

        double startX = from.x() + ux * NODE_RADIUS;
        double startY = from.y() + uy * NODE_RADIUS;
        double endX = to.x() - ux * NODE_RADIUS;
        double endY = to.y() - uy * NODE_RADIUS;

        graphics.setColor(EDGE_COLOR);
        graphics.drawLine((int) startX, (int) startY, (int) endX, (int) endY);

        drawArrowHead(graphics, endX, endY, ux, uy);
        drawWeightLabel(graphics, weight, (startX + endX) / 2.0, (startY + endY) / 2.0);
    }

    private void drawArrowHead(Graphics2D graphics, double x, double y, double ux, double uy) {
        double arrowLength = 14.0;
        double arrowWidth = 7.0;
        double leftX = x - arrowLength * ux + arrowWidth * uy;
        double leftY = y - arrowLength * uy - arrowWidth * ux;
        double rightX = x - arrowLength * ux - arrowWidth * uy;
        double rightY = y - arrowLength * uy + arrowWidth * ux;

        graphics.drawLine((int) x, (int) y, (int) leftX, (int) leftY);
        graphics.drawLine((int) x, (int) y, (int) rightX, (int) rightY);
    }

    private void drawSelfLoop(Graphics2D graphics, NodePosition node, int weight) {
        int loopSize = 42;
        int loopX = (int) node.x() - 12;
        int loopY = (int) node.y() - NODE_RADIUS - loopSize + 8;
        graphics.setColor(EDGE_COLOR);
        graphics.drawOval(loopX, loopY, loopSize, loopSize);
        drawArrowHead(graphics, loopX + loopSize - 4, loopY + 18, 0.9, -0.4);
        drawWeightLabel(graphics, weight, loopX + loopSize / 2.0, loopY - 6.0);
    }

    private void drawWeightLabel(Graphics2D graphics, int weight, double x, double y) {
        String text = String.valueOf(weight);
        FontMetrics metrics = graphics.getFontMetrics();
        int width = metrics.stringWidth(text);
        int height = metrics.getHeight();
        int boxX = (int) Math.round(x - width / 2.0 - 6);
        int boxY = (int) Math.round(y - height / 2.0);

        graphics.setColor(new Color(255, 255, 255, 220));
        graphics.fillRoundRect(boxX, boxY, width + 12, height, 12, 12);
        graphics.setColor(LABEL_COLOR);
        graphics.drawString(text, boxX + 6, boxY + metrics.getAscent());
    }

    private void drawNodes(Graphics2D graphics, Map<String, NodePosition> positions) {
        FontMetrics metrics = graphics.getFontMetrics();
        for (Map.Entry<String, NodePosition> entry : positions.entrySet()) {
            NodePosition position = entry.getValue();
            int x = (int) Math.round(position.x() - NODE_RADIUS);
            int y = (int) Math.round(position.y() - NODE_RADIUS);

            graphics.setColor(NODE_FILL);
            graphics.fillOval(x, y, NODE_RADIUS * 2, NODE_RADIUS * 2);
            graphics.setColor(NODE_BORDER);
            graphics.drawOval(x, y, NODE_RADIUS * 2, NODE_RADIUS * 2);

            String word = entry.getKey();
            int textWidth = metrics.stringWidth(word);
            int baseline = (int) Math.round(position.y() + metrics.getAscent() / 2.5);
            graphics.setColor(LABEL_COLOR);
            graphics.drawString(word, (int) Math.round(position.x() - textWidth / 2.0), baseline);
        }
    }

    private record NodePosition(double x, double y) {
    }
}
