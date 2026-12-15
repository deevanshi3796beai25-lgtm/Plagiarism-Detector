import java.io.File;
import java.io.IOException;
import java.sql.SQLException;

/** Picks the database if the JDBC driver is in lib/, otherwise a CSV file. */
public class Stores {
    public static HistoryStore open() {
        new File("data").mkdirs();
        try {
            return new JdbcComparisonStore(new Database("jdbc:sqlite:data/history.db"));
        } catch (SQLException e) {
            System.out.println("Database not available (" + e.getMessage() + "). Using a CSV file.");
        }
        try {
            return new CsvComparisonStore(new File("data/history.csv"));
        } catch (IOException e) {
            System.out.println("Could not read data/history.csv (" + e.getMessage() + "). History will not be saved.");
            return new ComparisonStore();
        }
    }
}
