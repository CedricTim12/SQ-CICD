package org.example;

public class Complexity {

    public String countVowels(String word) {
        int count = countVowelOccurrences(word);

        if (count == 0) {
            return getNoVowelMessage(word);
        } else {
            return getVowelCountMessage(count);
        }
    }

    private int countVowelOccurrences(String word) {
        int count = 0;
        String[] vowels = {"a", "e", "i", "o", "u"};

        for (String c : word.split("")) {
            for (String v : vowels) {
                if (c.equalsIgnoreCase(v)) {
                    count++;
                }
            }
        }
        return count;
    }

    private String getNoVowelMessage(String word) {
        if (word.isEmpty()) {
            return "empty string does not contain vowels";
        } else if (word.length() < 5) {
            return "word with less than 5 characters does not contain vowels";
        } else {
            return "word does not contain vowels";
        }
    }

    private String getVowelCountMessage(int count) {
        if (count == 1) {
            return "contains one vowel";
        } else if (count < 5) {
            return "contains few vowels";
        } else {
            return "contains many vowels";
        }
    }
}

