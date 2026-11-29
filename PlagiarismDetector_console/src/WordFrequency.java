import java.util.Comparator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Holds the word frequencies of ONE document.
 * Example: [data, data, learning] -> {data=2, learning=1}
 */
public class WordFrequency {

    // Encapsulation: the map is private, other classes use the methods below
    private final Map<String, Integer> frequencyMap = new HashMap<String, Integer>();
    private int totalWords;

    /** Builds the frequency map from an already-cleaned word list. */
    public WordFrequency(List<String> words) {
        for (String word : words) {
            // if the word is new put 1, otherwise add 1 to the old count
            Integer old = frequencyMap.get(word);
            frequencyMap.put(word, old == null ? 1 : old + 1);
        }
        totalWords = words.size();
    }

    public int getFrequency(String word) {
        return frequencyMap.getOrDefault(word, 0);
    }

    /** Total number of words (counting repeats). */
    public int getTotalWords() {
        return totalWords;
    }

    /** Number of different words. */
    public int getUniqueWordCount() {
        return frequencyMap.size();
    }

    /** Read-only view of the map (used by the cosine similarity in Phase 4). */
    public Map<String, Integer> getFrequencyMap() {
        return Collections.unmodifiableMap(frequencyMap);
    }

    /** The n most frequent words, highest count first (equal counts: A to Z). */
    public List<Map.Entry<String, Integer>> getTopWords(int n) {
        List<Map.Entry<String, Integer>> entries =
                new ArrayList<Map.Entry<String, Integer>>(frequencyMap.entrySet());
        Collections.sort(entries, new Comparator<Map.Entry<String, Integer>>() {
            @Override
            public int compare(Map.Entry<String, Integer> first, Map.Entry<String, Integer> second) {
                int byValue = second.getValue().compareTo(first.getValue());
                return (byValue != 0) ? byValue : first.getKey().compareTo(second.getKey());
            }
        });
        List<Map.Entry<String, Integer>> top = new ArrayList<Map.Entry<String, Integer>>();
        for (int i = 0; i < entries.size() && i < n; i++) {
            top.add(entries.get(i));
        }
        return top;
    }

    /** Words that appear in BOTH this document and the other one (A to Z). */
    public List<String> getCommonWords(WordFrequency other) {
        List<String> common = new ArrayList<String>();
        for (String word : frequencyMap.keySet()) {
            if (other.frequencyMap.containsKey(word)) {
                common.add(word);
            }
        }
        Collections.sort(common);
        return common;
    }

    /** Words that appear ONLY in this document (A to Z). */
    public List<String> getUniqueWords(WordFrequency other) {
        List<String> unique = new ArrayList<String>();
        for (String word : frequencyMap.keySet()) {
            if (!other.frequencyMap.containsKey(word)) {
                unique.add(word);
            }
        }
        Collections.sort(unique);
        return unique;
    }
}
