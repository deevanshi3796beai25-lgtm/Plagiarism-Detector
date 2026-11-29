# Smart Plagiarism Detection System

A Java-based console application that compares text documents and identifies similarities between them. It provides similarity results, common words, matching phrases, unique words, and comparison history.

## Features

- Compare **2 or more TXT files**
- Compare **two typed or pasted texts**
- Calculate and display **similarity percentage**
- Find **common words**
- Identify **matching phrases**
- Display words unique to each document
- View comparison **report history**
- Delete selected reports from history
- Clear comparison history
- Simple interactive **console-based interface**

## Technologies Used

- **Java 11+**
- Object-Oriented Programming (OOP)
- Java Collections
- File Handling
- String and Text Processing

## Project Structure

```text
PlagiarismDetector/
│
├── src/
│   ├── Main.java
│   ├── Document.java
│   ├── DocumentReader.java
│   ├── DocumentComparator.java
│   ├── SimilarityCalculator.java
│   ├── TextPreprocessor.java
│   ├── WordFrequency.java
│   ├── PhraseMatcher.java
│   ├── Comparison.java
│   ├── ComparisonResult.java
│   └── ComparisonStore.java
│
├── out/
│   └── Compiled .class files
│
├── samples/
│   ├── doc1.txt
│   ├── doc2.txt
│   ├── doc3.txt
│   ├── empty.txt
│   ├── stopwords.txt
│   └── notes.pdf
│
└── README.md
```

## Requirements

- Java **11 or newer**
- No external JAR files or libraries are required.

Check your Java version:

```bash
java -version
```

## How to Run

Open a terminal **inside the `PlagiarismDetector` folder**.

### Compile

```bash
javac -d out src/*.java
```

### Run

```bash
java -cp out Main
```

## Application Menu

When the application starts, the following menu is displayed:

```text
==============================================
   Smart Plagiarism Detection System
==============================================

1. Compare TXT files (2 or more)
2. Compare two typed/pasted texts
3. View report history
4. Delete from history
5. Exit
```

### 1. Compare TXT Files

Enter the paths of the TXT files separated by commas.

Example:

```text
samples/doc1.txt, samples/doc2.txt, samples/doc3.txt
```

The application compares the selected documents and displays the comparison results.

### 2. Compare Typed/Pasted Texts

You can enter two texts directly into the console.

After entering each text, type:

```text
END
```

on a new line to finish the input.

### 3. View Report History

Displays previously performed comparisons during the current program session, including the total number of saved comparisons and the highest similarity.

### 4. Delete from History

Allows selected comparison records to be deleted from the current history.

### 5. Exit

Closes the application.

## Comparison Results

For each comparison, the application displays:

- Similarity percentage
- Explanation of the similarity result
- Common words
- Matching phrases
- Words found only in Document A
- Words found only in Document B

Example output:

```text
==============================================
Document A vs Document B
==============================================

Similarity : 72.5%
Why        : ...

Common words (...)
Matching phrases (...)
Only in Document A: ...
Only in Document B: ...
```

## How the System Works

The application is divided into multiple Java classes, with each class handling a specific responsibility:

| Class | Responsibility |
|---|---|
| `Main` | Handles the console menu, input, and output |
| `Document` | Represents document data |
| `DocumentReader` | Reads document content |
| `TextPreprocessor` | Cleans and processes text |
| `WordFrequency` | Handles word-frequency analysis |
| `SimilarityCalculator` | Calculates document similarity |
| `PhraseMatcher` | Finds matching phrases |
| `DocumentComparator` | Coordinates document comparison |
| `ComparisonResult` | Stores comparison results |
| `Comparison` | Represents a comparison record |
| `ComparisonStore` | Maintains comparison history |

## Report History

Comparison history is stored **in memory while the program is running**.

Users can:

- View saved comparisons
- Check the highest similarity
- Delete selected records
- Clear the history

> History is not permanently stored after the application is closed.

## Sample Files

The `samples` folder contains test files that can be used to try the application.

Example:
text
samples/doc1.txt
samples/doc2.txt
samples/doc3.txt


## Learning Outcomes

This project demonstrates practical implementation of:

- Object-Oriented Programming
- Java Collections
- File Handling
- Text Processing
- String Manipulation
- Exception Handling
- Modular Java Program Design
- Console-Based Application Development

## Author

**Deevanshi**

CSE – Artificial Intelligence & Machine Learning

---

⭐ If you find this project useful, consider giving the repository a star!
