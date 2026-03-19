package lab1.service;

import lab1.graph.DirectedGraph;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.PriorityQueue;

public class ShortestPathService {
    public String calculateShortestPath(DirectedGraph graph, String word1, String word2) {
        String source = normalize(word1);
        String target = normalize(word2);
        if (graph == null || !graph.containsWord(source) || !graph.containsWord(target)) {
            return "No path because one or both words are not in the graph.";
        }

        Map<String, Integer> distance = new HashMap<>();
        Map<String, String> previous = new HashMap<>();
        PriorityQueue<PathNode> queue = new PriorityQueue<>(Comparator.comparingInt(PathNode::distance));

        for (String word : graph.getWords()) {
            distance.put(word, Integer.MAX_VALUE);
        }
        distance.put(source, 0);
        queue.add(new PathNode(source, 0));

        while (!queue.isEmpty()) {
            PathNode current = queue.poll();
            if (current.distance() > distance.get(current.word())) {
                continue;
            }
            if (current.word().equals(target)) {
                break;
            }

            for (Map.Entry<String, Integer> edge : graph.getOutgoing(current.word()).entrySet()) {
                int candidateDistance = current.distance() + edge.getValue();
                if (candidateDistance < distance.get(edge.getKey())) {
                    distance.put(edge.getKey(), candidateDistance);
                    previous.put(edge.getKey(), current.word());
                    queue.add(new PathNode(edge.getKey(), candidateDistance));
                }
            }
        }

        if (distance.get(target) == Integer.MAX_VALUE) {
            return "No path from \"" + source + "\" to \"" + target + "\".";
        }

        List<String> path = new ArrayList<>();
        String current = target;
        while (current != null) {
            path.add(0, current);
            current = previous.get(current);
        }

        return "Shortest path from \"" + source + "\" to \"" + target + "\": "
                + String.join(" -> ", path)
                + " (length: " + distance.get(target) + ")";
    }

    private String normalize(String word) {
        return word == null ? "" : word.toLowerCase(Locale.ROOT);
    }

    private record PathNode(String word, int distance) {
    }
}
