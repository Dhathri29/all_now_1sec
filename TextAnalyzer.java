import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

public class TextAnalyzer {

    // exclusion list
       private static final Set<String> EXCLUSIONS = new HashSet<>(Arrays.asList(
            "in", "on", "at", "by", "to", "for", "with", "about", "against", "between", "into", "through",
            "during", "before", "after", "above", "below", "from", "up", "down", "out", "over", "under",
            "again", "further", "then", "once",
            "i", "me", "we", "us", "you", "he", "him", "she", "her", "it", "they", "them",
            "my", "your", "his", "their", "our", "mine", "yours", "hers", "ours", "theirs",
            "and", "or", "but", "if", "while", "because", "as", "until", "of",
            "the", "a", "an",
            "is", "am", "are", "was", "were", "be", "been", "being",
            "do", "does", "did", "doing",
            "have", "has", "had", "having",
            "s", "that", "this", "not", "so" ));

    public static void main(String[] args) {

        String filePath = "moby.txt";
        Map<String, Integer> wordCount = new HashMap<>();

        try  {
            BufferedReader br = new BufferedReader(new FileReader(filePath));
            String line;
            while ((line = br.readLine()) != null) {
                // Normalize words: lowercase and split by non-letters
                String[] words = line.toLowerCase().split("[^a-z]+");
                for (String word : words) {
                    if (word.isEmpty())
                         continue;

                    // Handle apostrophes
                    if (word.endsWith("'s")) {
                        word = word.substring(0, word.length() - 2);
                    } else if (word.endsWith("s'")) {
                        word = word.substring(0, word.length() - 2) + "s";
                    }

                    // Ignore excluded words
                    if (EXCLUSIONS.contains(word)) 
                        continue;

                    // Ignore leftover "s" or single-letter words
                    if (word.equals("s") || word.length() == 1)
                         continue;

                    // Count word frequency
                    wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Total word count (after filtering)
        int totalWords = 0;
        for (int count : wordCount.values()) {
            totalWords += count;
        }
        System.out.println("Total Word Count (filtered): " + totalWords);

        // Top 5 most frequent words
        List<Map.Entry<String, Integer>> top5 = wordCount.entrySet()
                .stream()
                .sorted((a, b) -> b.getValue().compareTo(a.getValue()))
                .limit(5)
                .collect(Collectors.toList());

        System.out.println("\nTop 5 Most Frequent Words:");
        for (Map.Entry<String, Integer> entry : top5) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        // Unique words in alphabetical order - first 50
        List<String> uniqueWords = new ArrayList<>(wordCount.keySet());
        Collections.sort(uniqueWords);

        System.out.println("\nFirst 50 Unique Words - Alphabetical order:");
        uniqueWords.stream().limit(50).forEach(System.out::println);

    }
}
