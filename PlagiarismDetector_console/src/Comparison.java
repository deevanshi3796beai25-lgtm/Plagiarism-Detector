/**
 * One SAVED comparison (one row of the Report History).
 * It is different from ComparisonResult: that class holds the full in-memory
 * result of an analysis, this one only keeps the summary needed for the history.
 */
public class Comparison {

    private final int id;
    private final String documentA;
    private final String documentB;
    private final double similarityPercent;
    private final String level;
    private final int commonWordCount;
    private final int phraseCount;
    private final String createdAt;

    public Comparison(int id, String documentA, String documentB, double similarityPercent,
                      String level, int commonWordCount, int phraseCount, String createdAt) {
        this.id = id;
        this.documentA = documentA;
        this.documentB = documentB;
        this.similarityPercent = similarityPercent;
        this.level = level;
        this.commonWordCount = commonWordCount;
        this.phraseCount = phraseCount;
        this.createdAt = createdAt;
    }

    public int getId() { return id; }
    public String getDocumentA() { return documentA; }
    public String getDocumentB() { return documentB; }
    public double getSimilarityPercent() { return similarityPercent; }
    public String getLevel() { return level; }
    public int getCommonWordCount() { return commonWordCount; }
    public int getPhraseCount() { return phraseCount; }
    public String getCreatedAt() { return createdAt; }
}
