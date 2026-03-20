package lab1.tests;

import lab1.util.TextNormalizer;

import java.util.List;

public class TextNormalizerTest implements TestCase {
    @Override
    public String name() {
        return "TextNormalizerTest";
    }

    @Override
    public void run() {
        List<String> words = TextNormalizer.normalizeToWords("To @ explore strange new worlds,\nTo seek out new life and new civilizations?");
        Assert.equals(
                List.of("to", "explore", "strange", "new", "worlds", "to", "seek", "out", "new", "life", "and", "new", "civilizations"),
                words,
                "Text normalization should keep only lowercase words in sequence."
        );
    }
}

