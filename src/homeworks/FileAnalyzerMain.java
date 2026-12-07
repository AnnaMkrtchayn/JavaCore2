package homeworks;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class FileAnalyzerMain {

    public static void main(String[] args) {
        FileAnalyzer analyzer = new FileAnalyzer();
        String path = "file.txt";

        try {
            System.out.println("File Content");
            System.out.println(analyzer.readFile(path));
            System.out.println();

            System.out.println("Total words: " + analyzer.countWords(path));
            System.out.println("Total characters: " + analyzer.countCharacters(path));
            System.out.println("Total lines: " + analyzer.countLines(path));
            System.out.println("Word 'java' occurrences: " + analyzer.countWordOccurrences(path, "java"));
            System.out.println("Longest word: " + analyzer.findLongestWord(path));
            System.out.println("Character 'a' count: " + analyzer.countCharacter(path, 'a'));
            System.out.println("Longest line: " + analyzer.findLongestLine(path));

            // Бонусные методы
            System.out.println("Total sentences: " + analyzer.countSentences(path));
            System.out.println("Replaced Text ('Java' -> 'Python')");
            System.out.println(analyzer.replaceWord(path, "Java", "Python"));

            String reportPath = "analysis_report.txt";
            analyzer.writeAnalysisToFile(path, reportPath);
            System.out.println("Report written to: " + reportPath);

        } catch (IOException e) {
            System.out.println("Error while analyzing '" + path + "': " + e.getMessage());
        }

        System.out.println("Testing Non-Existing File");
        String missingPath = "not_existing_file.txt";
        try {
            analyzer.countWords(missingPath);
        } catch (IOException e) {
            System.out.println("File not found or cannot be read: " + missingPath);
        }

        System.out.println("Testing Empty File");
        String emptyPath = "empty_test_temp.txt";
        try {
            try (FileWriter writer = new FileWriter(emptyPath)) {
            }
            System.out.println("Empty file words: " + analyzer.countWords(emptyPath));
            System.out.println("Empty file lines: " + analyzer.countLines(emptyPath));
            System.out.println("Empty file longest word: '" + analyzer.findLongestWord(emptyPath) + "'");
        } catch (IOException e) {
            System.out.println("Error while testing empty file: " + e.getMessage());
        } finally {
            File tempFile = new File(emptyPath);
            if (tempFile.exists()) {
                tempFile.delete();
            }
        }
    }
}