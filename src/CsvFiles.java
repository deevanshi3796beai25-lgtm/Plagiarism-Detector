import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/** CSV export and import of the history (character streams), with validation. */
public class CsvFiles {
    static final String HEADER = "id,documentA,documentB,similarity,level,commonWords,phrases,createdAt,note";

    public String toCsv(List<Comparison> rows) {
        return rows.stream()
                .map(c -> Stream.of(c.getId(), c.getDocumentA(), c.getDocumentB(), c.getSimilarityPercent(),
                                c.getLevel(), c.getCommonWordCount(), c.getPhraseCount(), c.getCreatedAt(), c.getNote())
                        .map(value -> escape(String.valueOf(value)))
                        .collect(Collectors.joining(",")))
                .collect(Collectors.joining("\n", HEADER + "\n", rows.isEmpty() ? "" : "\n"));
    }

    public void write(List<Comparison> rows, File file) throws IOException {
        File folder = file.getAbsoluteFile().getParentFile();
        if (folder != null && !folder.exists() && !folder.mkdirs()) {
            throw new IOException("Cannot create folder " + folder);
        }
        try (Writer out = new FileWriter(file, StandardCharsets.UTF_8)) {
            out.write(toCsv(rows));
        }
    }

    public List<Comparison> read(File file) throws IOException {
        try (Reader in = new FileReader(file, StandardCharsets.UTF_8)) {
            return parse(in);
        }
    }

    public List<Comparison> parseText(String text) throws IOException {
        return parse(new StringReader(text));
    }

    /** Reads every record first; one bad row rejects the whole file. */
    private List<Comparison> parse(Reader in) throws IOException {
        List<List<String>> records = records(in);
        if (records.isEmpty() || !String.join(",", records.get(0)).replace("﻿", "").equals(HEADER)) {
            throw new IOException("Not a history CSV file (wrong header)");
        }
        List<Comparison> rows = new ArrayList<>();
        for (int i = 1; i < records.size(); i++) {
            List<String> f = records.get(i);
            try {
                if (f.size() != 9) {
                    throw new IllegalArgumentException("expected 9 columns");
                }
                double percent = Double.parseDouble(f.get(3));
                if (!(percent >= 0 && percent <= 100)) {
                    throw new IllegalArgumentException("similarity must be 0-100");
                }
                rows.add(new Comparison(Integer.parseInt(f.get(0)), f.get(1), f.get(2), percent, f.get(4),
                        Integer.parseInt(f.get(5)), Integer.parseInt(f.get(6)), f.get(7), f.get(8)));
            } catch (IllegalArgumentException e) {
                throw new IOException("Invalid CSV record " + (i + 1) + ": " + e.getMessage());
            }
        }
        return rows;
    }

    /** Quotes special characters and stops spreadsheet programs from running a cell as a formula. */
    private String escape(String value) {
        String v = !value.isEmpty() && "=+-@'".indexOf(value.charAt(0)) >= 0 ? "'" + value : value;
        return v.matches("(?s).*[,\"\r\n].*") ? "\"" + v.replace("\"", "\"\"") + "\"" : v;
    }

    /** Small CSV parser that understands quoted fields, commas and line breaks inside quotes. */
    private List<List<String>> records(Reader in) throws IOException {
        List<List<String>> records = new ArrayList<>();
        List<String> record = new ArrayList<>();
        StringBuilder field = new StringBuilder();
        StringBuilder all = new StringBuilder();
        char[] chunk = new char[4096];
        for (int n; (n = in.read(chunk)) != -1; ) {
            all.append(chunk, 0, n);
        }
        boolean quoted = false;
        for (int i = 0; i < all.length(); i++) {
            char c = all.charAt(i);
            if (quoted) {
                if (c != '"') {
                    field.append(c);
                } else if (i + 1 < all.length() && all.charAt(i + 1) == '"') {
                    field.append('"');
                    i++;
                } else {
                    quoted = false;
                }
            } else if (c == '"') {
                quoted = true;
            } else if (c == ',') {
                record.add(unprotect(field));
            } else if (c == '\n') {
                record.add(unprotect(field));
                records.add(record);
                record = new ArrayList<>();
            } else if (c != '\r') {
                field.append(c);
            }
        }
        if (quoted) {
            throw new IOException("Invalid CSV: a quote is not closed");
        }
        if (field.length() > 0 || !record.isEmpty()) {
            record.add(unprotect(field));
            records.add(record);
        }
        return records;
    }

    private String unprotect(StringBuilder field) {
        String v = field.toString();
        field.setLength(0);
        return v.startsWith("'") ? v.substring(1) : v;
    }
}
