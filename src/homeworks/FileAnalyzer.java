package homeworks;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileAnalyzer {

    public String readFile(String path) throws IOException {
        StringBuilder content = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line;
            boolean isFirstLine = true;
            while ((line = reader.readLine()) != null) {
                if (!isFirstLine) {
                    content.append(" ");
                }
                content.append(line);
                isFirstLine = false;
            }
        }
        return content.toString();
    }

    public int countWords(String path) throws IOException {
        String content = readFile(path);
        int wordCount = 0;
        boolean inWord = false;
        StringBuilder currentToken = new StringBuilder();

        for (int i = 0; i < content.length(); i++) {
            char ch = content.charAt(i);
            if (!Character.isWhitespace(ch)) {
                currentToken.append(ch);
                inWord = true;
            } else {
                if (inWord) {
                    if (!cleanWord(currentToken.toString()).isEmpty()) {
                        wordCount++;
                    }
                    currentToken.setLength(0);
                    inWord = false;
                }
            }
        }

        if (currentToken.length() > 0) {
            if (!cleanWord(currentToken.toString()).isEmpty()) {
                wordCount++;
            }
        }

        return wordCount;
    }

    public int countCharacters(String path) throws IOException {
        int charCount = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            int ch;
            while ((ch = reader.read()) != -1) {
                charCount++;
            }
        }
        return charCount;
    }

    public int countLines(String path) throws IOException {
        int lineCount = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            while (reader.readLine() != null) {
                lineCount++;
            }
        }
        return lineCount;
    }

    public int countWordOccurrences(String path, String word) throws IOException {
        if (word == null || word.trim().isEmpty()) {
            return 0;
        }

        String target = cleanWord(word).toLowerCase();
        if (target.isEmpty()) {
            return 0;
        }

        String content = readFile(path);
        int occurrences = 0;
        StringBuilder currentToken = new StringBuilder();

        for (int i = 0; i < content.length(); i++) {
            char ch = content.charAt(i);
            if (!Character.isWhitespace(ch)) {
                currentToken.append(ch);
            } else {
                if (currentToken.length() > 0) {
                    String cleaned = cleanWord(currentToken.toString()).toLowerCase();
                    if (cleaned.equals(target)) {
                        occurrences++;
                    }
                    currentToken.setLength(0);
                }
            }
        }

        if (currentToken.length() > 0) {
            String cleaned = cleanWord(currentToken.toString()).toLowerCase();
            if (cleaned.equals(target)) {
                occurrences++;
            }
        }

        return occurrences;
    }

    public String findLongestWord(String path) throws IOException {
        String content = readFile(path);
        String longestWord = "";
        StringBuilder currentToken = new StringBuilder();

        for (int i = 0; i < content.length(); i++) {
            char ch = content.charAt(i);
            if (!Character.isWhitespace(ch)) {
                currentToken.append(ch);
            } else {
                if (currentToken.length() > 0) {
                    String cleaned = cleanWord(currentToken.toString());
                    if (cleaned.length() > longestWord.length()) {
                        longestWord = cleaned;
                    }
                    currentToken.setLength(0);
                }
            }
        }

        if (currentToken.length() > 0) {
            String cleaned = cleanWord(currentToken.toString());
            if (cleaned.length() > longestWord.length()) {
                longestWord = cleaned;
            }
        }

        return longestWord;
    }

    public int countCharacter(String path, char c) throws IOException {
        int count = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            int ch;
            while ((ch = reader.read()) != -1) {
                if ((char) ch == c) {
                    count++;
                }
            }
        }
        return count;
    }

    public String findLongestLine(String path) throws IOException {
        String longestLine = "";
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.length() > longestLine.length()) {
                    longestLine = line;
                }
            }
        }
        return longestLine;
    }

    public int countSentences(String path) throws IOException {
        String content = readFile(path);
        int sentenceCount = 0;
        for (int i = 0; i < content.length(); i++) {
            char ch = content.charAt(i);
            if (ch == '.' || ch == '!' || ch == '?') {
                sentenceCount++;
            }
        }
        return sentenceCount;
    }

    public String replaceWord(String path, String oldWord, String newWord) throws IOException {
        String content = readFile(path);
        if (oldWord == null || oldWord.isEmpty() || content.isEmpty()) {
            return content;
        }

        StringBuilder result = new StringBuilder();
        StringBuilder currentToken = new StringBuilder();

        for (int i = 0; i < content.length(); i++) {
            char ch = content.charAt(i);
            if (!Character.isWhitespace(ch)) {
                currentToken.append(ch);
            } else {
                if (currentToken.length() > 0) {
                    String tokenStr = currentToken.toString();
                    String prefix = extractLeadingPunctuation(tokenStr);
                    String suffix = extractTrailingPunctuation(tokenStr);
                    String core = tokenStr.substring(prefix.length(), tokenStr.length() - suffix.length());

                    if (core.equals(oldWord)) {
                        result.append(prefix).append(newWord).append(suffix);
                    } else {
                        result.append(tokenStr);
                    }
                    currentToken.setLength(0);
                }
                result.append(ch);
            }
        }

        if (currentToken.length() > 0) {
            String tokenStr = currentToken.toString();
            String prefix = extractLeadingPunctuation(tokenStr);
            String suffix = extractTrailingPunctuation(tokenStr);
            String core = tokenStr.substring(prefix.length(), tokenStr.length() - suffix.length());

            if (core.equals(oldWord)) {
                result.append(prefix).append(newWord).append(suffix);
            } else {
                result.append(tokenStr);
            }
        }

        return result.toString();
    }

    public void writeAnalysisToFile(String path, String outputPath) throws IOException {
        int words = countWords(path);
        int characters = countCharacters(path);
        int lines = countLines(path);
        String longestWord = findLongestWord(path);
        String longestLine = findLongestLine(path);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputPath))) {
            writer.write("File Analysis Report");
            writer.newLine();
            writer.newLine();
            writer.write("Total words: " + words);
            writer.newLine();
            writer.write("Total characters: " + characters);
            writer.newLine();
            writer.write("Total lines: " + lines);
            writer.newLine();
            writer.write("Longest word : " + longestWord);
            writer.newLine();
            writer.write("Longest line: " + longestLine);
            writer.newLine();
        }
    }

    private String cleanWord(String token) {
        if (token == null) {
            return "";
        }
        String prefix = extractLeadingPunctuation(token);
        String suffix = extractTrailingPunctuation(token);
        int start = prefix.length();
        int end = token.length() - suffix.length();
        if (start >= end) {
            return "";
        }
        return token.substring(start, end);
    }

    private String extractLeadingPunctuation(String token) {
        int i = 0;
        while (i < token.length() && !Character.isLetterOrDigit(token.charAt(i))) {
            i++;
        }
        return token.substring(0, i);
    }

    private String extractTrailingPunctuation(String token) {
        int i = token.length() - 1;
        while (i >= 0 && !Character.isLetterOrDigit(token.charAt(i))) {
            i--;
        }
        return token.substring(i + 1);
    }
}