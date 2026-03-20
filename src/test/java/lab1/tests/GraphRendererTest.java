package lab1.tests;

import lab1.graph.DirectedGraph;
import lab1.service.GraphRenderer;
import lab1.service.TextGraphService;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.nio.file.Files;
import java.nio.file.Path;

public class GraphRendererTest implements TestCase {
    @Override
    public String name() {
        return "GraphRendererTest";
    }

    @Override
    public void run() throws Exception {
        DirectedGraph graph = new TextGraphService().buildGraphFromText("To explore strange new worlds. To seek out new life.");
        Path output = Path.of("out", "graph-render-test.png");
        Path rendered = new GraphRenderer(output).render(graph);

        Assert.equals(output, rendered, "Graph renderer should return the generated image path.");
        Assert.isTrue(Files.exists(rendered), "Graph renderer should generate an image file.");
        BufferedImage image = ImageIO.read(rendered.toFile());
        Assert.isTrue(image != null, "Graph renderer should write a readable PNG image.");
        Assert.equals(1400, image.getWidth(), "Rendered image width should match configured canvas size.");
        Assert.equals(1000, image.getHeight(), "Rendered image height should match configured canvas size.");
    }
}
