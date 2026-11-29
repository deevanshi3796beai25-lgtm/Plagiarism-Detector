import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Keeps the saved comparisons (the Report History) in an ordinary ArrayList.
 * The rest of the program only calls save / findAll / delete / count.
 * The history lives while the application is open (it is not written to a file).
 */
public class ComparisonStore {

    private static final DateTimeFormatter TIME_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final List<Comparison> saved = new ArrayList<Comparison>();
    private int nextId = 1;

    /** Saves every result of one analysis. */
    public void saveAll(List<ComparisonResult> results) {
        String now = LocalDateTime.now().format(TIME_FORMAT);
        for (ComparisonResult result : results) {
            saved.add(new Comparison(nextId++,
                    result.getDocumentA(),
                    result.getDocumentB(),
                    result.getSimilarityPercent(),
                    result.getSimilarityLevel(),
                    result.getCommonWords().size(),
                    result.getMatchingPhrases().size(),
                    now));
        }
    }

    /** Returns all saved comparisons, newest first. */
    public List<Comparison> findAll() {
        List<Comparison> list = new ArrayList<Comparison>();
        for (int i = saved.size() - 1; i >= 0; i--) {
            list.add(saved.get(i));
        }
        return list;
    }

    /** Deletes the given rows. Returns how many rows were really deleted. */
    public int deleteByIds(List<Integer> ids) {
        int deleted = 0;
        Iterator<Comparison> iterator = saved.iterator();
        while (iterator.hasNext()) {
            Comparison comparison = iterator.next();
            if (ids.contains(comparison.getId())) {
                iterator.remove();
                deleted++;
            }
        }
        return deleted;
    }

    /** Deletes the whole history. Returns how many rows were deleted. */
    public int deleteAll() {
        int deleted = saved.size();
        saved.clear();
        return deleted;
    }

    /** Number of saved comparisons. */
    public int count() {
        return saved.size();
    }

    /** Highest saved similarity, or -1 when nothing is saved yet. */
    public double highestSimilarity() {
        double highest = -1;
        for (Comparison comparison : saved) {
            if (comparison.getSimilarityPercent() > highest) {
                highest = comparison.getSimilarityPercent();
            }
        }
        return highest;
    }
}
