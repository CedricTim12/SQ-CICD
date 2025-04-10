import org.example.Complexity;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ComplexityTest {
    @Test
    public void testEmptyString() {
        Complexity vowelCounter = new Complexity();
        String result = vowelCounter.countVowels("");
        assertEquals("empty string does not contain vowels", result);
    }

    @Test
    public void testStringWithoutVowels() {
        Complexity vowelCounter = new Complexity();
        String result = vowelCounter.countVowels("bcdfg");
        assertEquals("word does not contain vowels", result);
    }

    @Test
    public void testStringWithoutVowelsShort() {
        Complexity vowelCounter = new Complexity();
        String result = vowelCounter.countVowels("bcdg");
        assertEquals("word with less than 5 characters does not contain vowels", result);
    }

    @Test
    public void testStringWithOneVowel() {
        Complexity vowelCounter = new Complexity();
        String result = vowelCounter.countVowels("cat");
        assertEquals("contains one vowel", result);
    }

    @Test
    public void testStringWithFewVowels() {
        Complexity vowelCounter = new Complexity();
        String result = vowelCounter.countVowels("audio");
        assertEquals("contains few vowels", result);
    }

    @Test
    public void testStringWithManyVowels() {
        Complexity vowelCounter = new Complexity();
        String result = vowelCounter.countVowels("beautiful");
        assertEquals("contains many vowels", result);
    }

    @Test
    public void testStringWithVowelsIncludingUppercase() {
        Complexity vowelCounter = new Complexity();
        String result = vowelCounter.countVowels("Abcdef");
        assertEquals("contains few vowels", result);
    }

    @Test
    public void testStringWithVowelsAndDifferentLength() {
        Complexity vowelCounter = new Complexity();
        String result = vowelCounter.countVowels("aeiou");
        assertEquals("contains many vowels", result);
    }
}