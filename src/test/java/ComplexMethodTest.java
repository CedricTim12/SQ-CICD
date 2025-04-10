import org.example.ComplexMethod;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ComplexMethodTest {
    @Test
    public void testIntToEnglishValue_One() {
        ComplexMethod complexMethod = new ComplexMethod();
        String result = complexMethod.intToEnglishValue(1);
        assertEquals("One", result);
    }

    @Test
    public void testIntToEnglishValue_Two() {
        ComplexMethod complexMethod = new ComplexMethod();
        String result = complexMethod.intToEnglishValue(2);
        assertEquals("Two", result);
    }

    @Test
    public void testIntToEnglishValue_Three() {
        ComplexMethod complexMethod = new ComplexMethod();
        String result = complexMethod.intToEnglishValue(3);
        assertEquals("Three", result);
    }

    @Test
    public void testIntToEnglishValue_Four() {
        ComplexMethod complexMethod = new ComplexMethod();
        String result = complexMethod.intToEnglishValue(4);
        assertEquals("Four", result);
    }

    @Test
    public void testIntToEnglishValue_Five() {
        ComplexMethod complexMethod = new ComplexMethod();
        String result = complexMethod.intToEnglishValue(5);
        assertEquals("Five", result);
    }

    @Test
    public void testIntToEnglishValue_Six() {
        ComplexMethod complexMethod = new ComplexMethod();
        String result = complexMethod.intToEnglishValue(6);
        assertEquals("Six", result);
    }

    @Test
    public void testIntToEnglishValue_InvalidInput() {
        ComplexMethod complexMethod = new ComplexMethod();
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> {
            complexMethod.intToEnglishValue(7);
        });
    }
}