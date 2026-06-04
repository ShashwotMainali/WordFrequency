import java.util.*;
import java.util.stream.Collectors;

public class WordFrequency {

    public static List<Map.Entry<String, Integer>> getTopThreeWords(String sentence) {

        // Convert to lowercase and remove punctuation
        String cleanedSentence = sentence.toLowerCase()
                .replaceAll("[^a-z0-9\\s]", "");

        // Count word frequencies
        Map<String, Integer> frequencyMap = new HashMap<>();

        for (String word : cleanedSentence.split("\\s+")) {
            if (!word.isEmpty()) {
                frequencyMap.put(word,
                        frequencyMap.getOrDefault(word, 0) + 1);
            }
        }

        // Sort by frequency descending and get top 3
        return frequencyMap.entrySet()
                .stream()
                .sorted((e1, e2) -> e2.getValue().compareTo(e1.getValue()))
                .limit(3)
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a sentence:");
        String input = scanner.nextLine();

        List<Map.Entry<String, Integer>> result = getTopThreeWords(input);

        System.out.println("Top 3 most frequent words:");
        System.out.println(result);

        scanner.close();
    }
}