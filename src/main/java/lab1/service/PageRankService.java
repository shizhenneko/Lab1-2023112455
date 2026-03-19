package lab1.service;

import lab1.graph.DirectedGraph;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

public class PageRankService {
    private static final double DAMPING = 0.85;
    private static final double EPSILON = 1.0E-9;
    private static final int MAX_ITERATIONS = 200;

    public Double calculatePageRank(DirectedGraph graph, String word) {
        String target = normalize(word);
        if (graph == null || !graph.containsWord(target) || graph.size() == 0) {
            return null;
        }
        return calculateAll(graph).get(target);
    }

    public Map<String, Double> calculateAll(DirectedGraph graph) {
        Map<String, Double> scores = new LinkedHashMap<>();
        if (graph == null || graph.size() == 0) {
            return scores;
        }

        int nodeCount = graph.size();
        double initialScore = 1.0 / nodeCount;
        for (String word : graph.getWords()) {
            scores.put(word, initialScore);
        }

        for (int iteration = 0; iteration < MAX_ITERATIONS; iteration++) {
            Map<String, Double> next = new LinkedHashMap<>();
            double base = (1.0 - DAMPING) / nodeCount;
            for (String word : graph.getWords()) {
                next.put(word, base);
            }

            for (String source : graph.getWords()) {
                Map<String, Integer> outgoing = graph.getOutgoing(source);
                if (outgoing.isEmpty()) {
                    distributeSinkScore(graph, source, scores.get(source), next);
                    continue;
                }

                double share = scores.get(source) / outgoing.size();
                for (String target : outgoing.keySet()) {
                    next.put(target, next.get(target) + DAMPING * share);
                }
            }

            double delta = 0.0;
            for (String word : graph.getWords()) {
                delta += Math.abs(next.get(word) - scores.get(word));
            }
            scores = next;
            if (delta < EPSILON) {
                break;
            }
        }

        return scores;
    }

    private void distributeSinkScore(DirectedGraph graph, String source, double score, Map<String, Double> next) {
        int recipients = Math.max(1, graph.size() - 1);
        for (String word : graph.getWords()) {
            if (!word.equals(source) || recipients == 1) {
                double contribution = DAMPING * score / recipients;
                next.put(word, next.get(word) + contribution);
            }
        }
    }

    private String normalize(String word) {
        return word == null ? "" : word.toLowerCase(Locale.ROOT);
    }
}
