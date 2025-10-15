package com.example.wordscounter;  // 👈 make sure this matches YOUR package name

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TextMetricsCalculator {

    // Using regex for sentences and numbers
    public int countSentences(String text) {
        if (text == null || text.trim().isEmpty()) return 0;
        Pattern pattern = Pattern.compile("[^.!?]+[.!?]");
        Matcher matcher = pattern.matcher(text);
        int count = 0;
        while (matcher.find()) count++;
        if (count == 0 && text.trim().length() > 0) return 1;
        return count;
    }

    public int countNumbers(String text) {
        if (text == null || text.isEmpty()) return 0;
        Pattern pattern = Pattern.compile("\\b\\d+\\b");
        Matcher matcher = pattern.matcher(text);
        int count = 0;
        while (matcher.find()) count++;
        return count;
    }

    // Without regex
    public int countWords(String text) {
        if (text == null) return 0;
        String trimmed = text.trim();
        if (trimmed.isEmpty()) return 0;
        String[] words = trimmed.split("[\\s,\\.]+");
        return words.length;
    }

    public int countChars(String text) {
        if (text == null) return 0;
        return text.length();
    }
}
