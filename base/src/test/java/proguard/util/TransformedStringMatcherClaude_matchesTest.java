package proguard.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for {@link TransformedStringMatcher#matches(String)} and
 * {@link TransformedStringMatcher#matches(String, int, int)}.
 * Tests the matches methods that apply transformation before matching.
 */
public class TransformedStringMatcherClaude_matchesTest {

    /**
     * Tests matches with a simple uppercase transformation.
     * Verifies that the string is transformed before matching.
     */
    @Test
    public void testMatches_withUppercaseTransformation() {
        // Arrange
        StringFunction toUpperCase = new StringFunction() {
            @Override
            public String transform(String string) {
                return string.toUpperCase();
            }
        };

        StringMatcher exactMatcher = new StringMatcher() {
            @Override
            protected boolean matches(String string, int beginOffset, int endOffset) {
                return string.substring(beginOffset, endOffset).equals("HELLO");
            }

            @Override
            public boolean matches(String string) {
                return string.equals("HELLO");
            }
        };

        TransformedStringMatcher matcher = new TransformedStringMatcher(toUpperCase, exactMatcher);

        // Act & Assert
        assertTrue(matcher.matches("hello"), "Should match 'hello' after uppercase transformation");
        assertTrue(matcher.matches("HELLO"), "Should match 'HELLO'");
        assertTrue(matcher.matches("HeLLo"), "Should match 'HeLLo' after uppercase transformation");
        assertFalse(matcher.matches("world"), "Should not match 'world'");
        assertFalse(matcher.matches(""), "Should not match empty string");
    }

    /**
     * Tests matches with a lowercase transformation.
     * Verifies proper transformation and matching.
     */
    @Test
    public void testMatches_withLowercaseTransformation() {
        // Arrange
        StringFunction toLowerCase = new StringFunction() {
            @Override
            public String transform(String string) {
                return string.toLowerCase();
            }
        };

        StringMatcher exactMatcher = new StringMatcher() {
            @Override
            protected boolean matches(String string, int beginOffset, int endOffset) {
                return string.substring(beginOffset, endOffset).equals("test");
            }

            @Override
            public boolean matches(String string) {
                return string.equals("test");
            }
        };

        TransformedStringMatcher matcher = new TransformedStringMatcher(toLowerCase, exactMatcher);

        // Act & Assert
        assertTrue(matcher.matches("TEST"), "Should match 'TEST' after lowercase transformation");
        assertTrue(matcher.matches("test"), "Should match 'test'");
        assertTrue(matcher.matches("TeSt"), "Should match 'TeSt' after lowercase transformation");
        assertFalse(matcher.matches("other"), "Should not match 'other'");
    }

    /**
     * Tests matches with identity transformation (no-op).
     * Verifies that matching works without transformation.
     */
    @Test
    public void testMatches_withIdentityTransformation() {
        // Arrange
        StringFunction identity = new StringFunction() {
            @Override
            public String transform(String string) {
                return string;
            }
        };

        StringMatcher exactMatcher = new StringMatcher() {
            @Override
            protected boolean matches(String string, int beginOffset, int endOffset) {
                return string.substring(beginOffset, endOffset).equals("exact");
            }

            @Override
            public boolean matches(String string) {
                return string.equals("exact");
            }
        };

        TransformedStringMatcher matcher = new TransformedStringMatcher(identity, exactMatcher);

        // Act & Assert
        assertTrue(matcher.matches("exact"), "Should match 'exact' with identity transformation");
        assertFalse(matcher.matches("EXACT"), "Should not match 'EXACT' (case-sensitive)");
        assertFalse(matcher.matches("other"), "Should not match 'other'");
    }

    /**
     * Tests matches with empty string input.
     * Verifies handling of empty string.
     */
    @Test
    public void testMatches_withEmptyString() {
        // Arrange
        StringFunction toUpperCase = new StringFunction() {
            @Override
            public String transform(String string) {
                return string.toUpperCase();
            }
        };

        StringMatcher emptyMatcher = new StringMatcher() {
            @Override
            protected boolean matches(String string, int beginOffset, int endOffset) {
                return string.substring(beginOffset, endOffset).isEmpty();
            }

            @Override
            public boolean matches(String string) {
                return string.isEmpty();
            }
        };

        TransformedStringMatcher matcher = new TransformedStringMatcher(toUpperCase, emptyMatcher);

        // Act & Assert
        assertTrue(matcher.matches(""), "Should match empty string");
        assertFalse(matcher.matches("a"), "Should not match non-empty string");
    }

    /**
     * Tests matches with transformation that always returns empty string.
     * Verifies that transformation is applied before matching.
     */
    @Test
    public void testMatches_transformationReturnsEmpty() {
        // Arrange
        StringFunction alwaysEmpty = new StringFunction() {
            @Override
            public String transform(String string) {
                return "";
            }
        };

        StringMatcher emptyMatcher = new StringMatcher() {
            @Override
            protected boolean matches(String string, int beginOffset, int endOffset) {
                return string.substring(beginOffset, endOffset).isEmpty();
            }

            @Override
            public boolean matches(String string) {
                return string.isEmpty();
            }
        };

        TransformedStringMatcher matcher = new TransformedStringMatcher(alwaysEmpty, emptyMatcher);

        // Act & Assert
        assertTrue(matcher.matches("anything"), "Should match any string as transformation returns empty");
        assertTrue(matcher.matches("test"), "Should match as transformation returns empty");
        assertTrue(matcher.matches(""), "Should match empty string");
    }

    /**
     * Tests matches with transformation that adds prefix.
     * Verifies transformation is applied correctly.
     */
    @Test
    public void testMatches_withPrefixTransformation() {
        // Arrange
        StringFunction addPrefix = new StringFunction() {
            @Override
            public String transform(String string) {
                return "prefix_" + string;
            }
        };

        StringMatcher startsWithMatcher = new StringMatcher() {
            @Override
            protected boolean matches(String string, int beginOffset, int endOffset) {
                return string.substring(beginOffset, endOffset).startsWith("prefix_");
            }

            @Override
            public boolean matches(String string) {
                return string.startsWith("prefix_");
            }
        };

        TransformedStringMatcher matcher = new TransformedStringMatcher(addPrefix, startsWithMatcher);

        // Act & Assert
        assertTrue(matcher.matches("test"), "Should match 'test' after adding prefix");
        assertTrue(matcher.matches("anything"), "Should match any string after adding prefix");
        assertTrue(matcher.matches(""), "Should match empty string after adding prefix");
    }

    /**
     * Tests matches with transformation that removes special characters.
     * Verifies complex transformation logic.
     */
    @Test
    public void testMatches_withRemoveSpecialCharsTransformation() {
        // Arrange
        StringFunction removeSpecialChars = new StringFunction() {
            @Override
            public String transform(String string) {
                return string.replaceAll("[^a-zA-Z0-9]", "");
            }
        };

        StringMatcher alphanumericMatcher = new StringMatcher() {
            @Override
            protected boolean matches(String string, int beginOffset, int endOffset) {
                return string.substring(beginOffset, endOffset).equals("hello123");
            }

            @Override
            public boolean matches(String string) {
                return string.equals("hello123");
            }
        };

        TransformedStringMatcher matcher = new TransformedStringMatcher(removeSpecialChars, alphanumericMatcher);

        // Act & Assert
        assertTrue(matcher.matches("hello123"), "Should match alphanumeric string");
        assertTrue(matcher.matches("hello-1-2-3"), "Should match after removing dashes");
        assertTrue(matcher.matches("hello!@#123"), "Should match after removing special chars");
        assertTrue(matcher.matches("h.e.l.l.o.1.2.3"), "Should match after removing dots");
        assertFalse(matcher.matches("hello"), "Should not match without numbers");
        assertFalse(matcher.matches("123"), "Should not match without letters");
    }

    /**
     * Tests matches with trim transformation.
     * Verifies whitespace handling.
     */
    @Test
    public void testMatches_withTrimTransformation() {
        // Arrange
        StringFunction trim = new StringFunction() {
            @Override
            public String transform(String string) {
                return string.trim();
            }
        };

        StringMatcher exactMatcher = new StringMatcher() {
            @Override
            protected boolean matches(String string, int beginOffset, int endOffset) {
                return string.substring(beginOffset, endOffset).equals("test");
            }

            @Override
            public boolean matches(String string) {
                return string.equals("test");
            }
        };

        TransformedStringMatcher matcher = new TransformedStringMatcher(trim, exactMatcher);

        // Act & Assert
        assertTrue(matcher.matches("test"), "Should match 'test'");
        assertTrue(matcher.matches("  test"), "Should match '  test' after trim");
        assertTrue(matcher.matches("test  "), "Should match 'test  ' after trim");
        assertTrue(matcher.matches("  test  "), "Should match '  test  ' after trim");
        assertFalse(matcher.matches("  other  "), "Should not match different string");
    }

    /**
     * Tests matches with complex multi-step transformation.
     * Verifies chained transformation operations.
     */
    @Test
    public void testMatches_withComplexTransformation() {
        // Arrange - trim then uppercase
        StringFunction complexTransform = new StringFunction() {
            @Override
            public String transform(String string) {
                return string.trim().toUpperCase();
            }
        };

        StringMatcher exactMatcher = new StringMatcher() {
            @Override
            protected boolean matches(String string, int beginOffset, int endOffset) {
                return string.substring(beginOffset, endOffset).equals("HELLO");
            }

            @Override
            public boolean matches(String string) {
                return string.equals("HELLO");
            }
        };

        TransformedStringMatcher matcher = new TransformedStringMatcher(complexTransform, exactMatcher);

        // Act & Assert
        assertTrue(matcher.matches("hello"), "Should match 'hello' after trim and uppercase");
        assertTrue(matcher.matches("  hello  "), "Should match '  hello  ' after trim and uppercase");
        assertTrue(matcher.matches("HELLO"), "Should match 'HELLO'");
        assertTrue(matcher.matches("  HELLO  "), "Should match '  HELLO  ' after trim");
        assertFalse(matcher.matches("world"), "Should not match 'world'");
    }

    /**
     * Tests matches with matcher that always returns true.
     * Verifies any input matches when matcher accepts all.
     */
    @Test
    public void testMatches_withAlwaysTrueMatcher() {
        // Arrange
        StringFunction reverse = new StringFunction() {
            @Override
            public String transform(String string) {
                return new StringBuilder(string).reverse().toString();
            }
        };

        StringMatcher alwaysTrue = new StringMatcher() {
            @Override
            protected boolean matches(String string, int beginOffset, int endOffset) {
                return true;
            }

            @Override
            public boolean matches(String string) {
                return true;
            }
        };

        TransformedStringMatcher matcher = new TransformedStringMatcher(reverse, alwaysTrue);

        // Act & Assert
        assertTrue(matcher.matches("hello"), "Should match any string");
        assertTrue(matcher.matches(""), "Should match empty string");
        assertTrue(matcher.matches("test123"), "Should match any input");
    }

    /**
     * Tests matches with matcher that always returns false.
     * Verifies no input matches when matcher rejects all.
     */
    @Test
    public void testMatches_withAlwaysFalseMatcher() {
        // Arrange
        StringFunction toUpperCase = new StringFunction() {
            @Override
            public String transform(String string) {
                return string.toUpperCase();
            }
        };

        StringMatcher alwaysFalse = new StringMatcher() {
            @Override
            protected boolean matches(String string, int beginOffset, int endOffset) {
                return false;
            }

            @Override
            public boolean matches(String string) {
                return false;
            }
        };

        TransformedStringMatcher matcher = new TransformedStringMatcher(toUpperCase, alwaysFalse);

        // Act & Assert
        assertFalse(matcher.matches("hello"), "Should not match any string");
        assertFalse(matcher.matches(""), "Should not match empty string");
        assertFalse(matcher.matches("anything"), "Should not match any input");
    }

    /**
     * Tests matches with reverse transformation.
     * Verifies string reversal is applied before matching.
     */
    @Test
    public void testMatches_withReverseTransformation() {
        // Arrange
        StringFunction reverse = new StringFunction() {
            @Override
            public String transform(String string) {
                return new StringBuilder(string).reverse().toString();
            }
        };

        StringMatcher exactMatcher = new StringMatcher() {
            @Override
            protected boolean matches(String string, int beginOffset, int endOffset) {
                return string.substring(beginOffset, endOffset).equals("olleh");
            }

            @Override
            public boolean matches(String string) {
                return string.equals("olleh");
            }
        };

        TransformedStringMatcher matcher = new TransformedStringMatcher(reverse, exactMatcher);

        // Act & Assert
        assertTrue(matcher.matches("hello"), "Should match 'hello' after reversal to 'olleh'");
        assertFalse(matcher.matches("olleh"), "Should not match 'olleh' (reverses to 'hello')");
        assertFalse(matcher.matches("world"), "Should not match 'world'");
    }

    /**
     * Tests matches with substring extraction transformation.
     * Verifies partial string extraction and matching.
     */
    @Test
    public void testMatches_withSubstringTransformation() {
        // Arrange - extract first 3 characters
        StringFunction firstThreeChars = new StringFunction() {
            @Override
            public String transform(String string) {
                return string.length() >= 3 ? string.substring(0, 3) : string;
            }
        };

        StringMatcher exactMatcher = new StringMatcher() {
            @Override
            protected boolean matches(String string, int beginOffset, int endOffset) {
                return string.substring(beginOffset, endOffset).equals("hel");
            }

            @Override
            public boolean matches(String string) {
                return string.equals("hel");
            }
        };

        TransformedStringMatcher matcher = new TransformedStringMatcher(firstThreeChars, exactMatcher);

        // Act & Assert
        assertTrue(matcher.matches("hello"), "Should match 'hello' (first 3 chars: 'hel')");
        assertTrue(matcher.matches("help"), "Should match 'help' (first 3 chars: 'hel')");
        assertTrue(matcher.matches("hel"), "Should match 'hel'");
        assertFalse(matcher.matches("he"), "Should not match 'he' (less than 3 chars)");
        assertFalse(matcher.matches("world"), "Should not match 'world' (first 3 chars: 'wor')");
    }

    /**
     * Tests matches with length-based matching after transformation.
     * Verifies transformation result length is checked.
     */
    @Test
    public void testMatches_withLengthBasedMatcher() {
        // Arrange
        StringFunction identity = new StringFunction() {
            @Override
            public String transform(String string) {
                return string;
            }
        };

        StringMatcher lengthMatcher = new StringMatcher() {
            @Override
            protected boolean matches(String string, int beginOffset, int endOffset) {
                return string.substring(beginOffset, endOffset).length() == 5;
            }

            @Override
            public boolean matches(String string) {
                return string.length() == 5;
            }
        };

        TransformedStringMatcher matcher = new TransformedStringMatcher(identity, lengthMatcher);

        // Act & Assert
        assertTrue(matcher.matches("hello"), "Should match string of length 5");
        assertTrue(matcher.matches("world"), "Should match string of length 5");
        assertFalse(matcher.matches("hi"), "Should not match string of length 2");
        assertFalse(matcher.matches("toolong"), "Should not match string of length 7");
        assertFalse(matcher.matches(""), "Should not match empty string");
    }

    /**
     * Tests matches with contains check after transformation.
     * Verifies substring matching on transformed string.
     */
    @Test
    public void testMatches_withContainsMatcher() {
        // Arrange
        StringFunction toLowerCase = new StringFunction() {
            @Override
            public String transform(String string) {
                return string.toLowerCase();
            }
        };

        StringMatcher containsMatcher = new StringMatcher() {
            @Override
            protected boolean matches(String string, int beginOffset, int endOffset) {
                return string.substring(beginOffset, endOffset).contains("test");
            }

            @Override
            public boolean matches(String string) {
                return string.contains("test");
            }
        };

        TransformedStringMatcher matcher = new TransformedStringMatcher(toLowerCase, containsMatcher);

        // Act & Assert
        assertTrue(matcher.matches("test"), "Should match 'test'");
        assertTrue(matcher.matches("testing"), "Should match 'testing'");
        assertTrue(matcher.matches("this is a TEST"), "Should match after lowercase transformation");
        assertTrue(matcher.matches("mytestfile"), "Should match 'mytestfile'");
        assertFalse(matcher.matches("hello"), "Should not match 'hello'");
    }

    /**
     * Tests matches with null transformation result handling.
     * Note: This tests the behavior when transformation could return null,
     * though the actual implementation may throw NPE.
     */
    @Test
    public void testMatches_withNullTransformationResult() {
        // Arrange - transformation that returns null
        StringFunction nullTransform = new StringFunction() {
            @Override
            public String transform(String string) {
                return null;
            }
        };

        StringMatcher nullCheckMatcher = new StringMatcher() {
            @Override
            protected boolean matches(String string, int beginOffset, int endOffset) {
                return string == null;
            }

            @Override
            public boolean matches(String string) {
                return string == null;
            }
        };

        TransformedStringMatcher matcher = new TransformedStringMatcher(nullTransform, nullCheckMatcher);

        // Act & Assert
        assertTrue(matcher.matches("anything"), "Should match when transformation returns null and matcher expects null");
    }

    /**
     * Tests matches with numeric transformation.
     * Verifies transformation that extracts digits.
     */
    @Test
    public void testMatches_withNumericExtractionTransformation() {
        // Arrange - extract only digits
        StringFunction extractDigits = new StringFunction() {
            @Override
            public String transform(String string) {
                return string.replaceAll("[^0-9]", "");
            }
        };

        StringMatcher exactMatcher = new StringMatcher() {
            @Override
            protected boolean matches(String string, int beginOffset, int endOffset) {
                return string.substring(beginOffset, endOffset).equals("123");
            }

            @Override
            public boolean matches(String string) {
                return string.equals("123");
            }
        };

        TransformedStringMatcher matcher = new TransformedStringMatcher(extractDigits, exactMatcher);

        // Act & Assert
        assertTrue(matcher.matches("123"), "Should match '123'");
        assertTrue(matcher.matches("abc123def"), "Should match after extracting digits");
        assertTrue(matcher.matches("1-2-3"), "Should match after extracting digits");
        assertFalse(matcher.matches("456"), "Should not match different digits");
        assertFalse(matcher.matches("abc"), "Should not match non-numeric string");
    }

    /**
     * Tests matches is deterministic.
     * Verifies same input produces same output.
     */
    @Test
    public void testMatches_isDeterministic() {
        // Arrange
        StringFunction toUpperCase = new StringFunction() {
            @Override
            public String transform(String string) {
                return string.toUpperCase();
            }
        };

        StringMatcher exactMatcher = new StringMatcher() {
            @Override
            protected boolean matches(String string, int beginOffset, int endOffset) {
                return string.substring(beginOffset, endOffset).equals("TEST");
            }

            @Override
            public boolean matches(String string) {
                return string.equals("TEST");
            }
        };

        TransformedStringMatcher matcher = new TransformedStringMatcher(toUpperCase, exactMatcher);

        // Act
        boolean result1 = matcher.matches("test");
        boolean result2 = matcher.matches("test");
        boolean result3 = matcher.matches("test");

        // Assert
        assertTrue(result1, "First call should match");
        assertTrue(result2, "Second call should match");
        assertTrue(result3, "Third call should match");
        assertEquals(result1, result2, "Results should be consistent");
        assertEquals(result2, result3, "Results should be consistent");
    }

    /**
     * Tests matches with special Unicode characters.
     * Verifies handling of Unicode in transformation and matching.
     */
    @Test
    public void testMatches_withUnicodeCharacters() {
        // Arrange
        StringFunction toUpperCase = new StringFunction() {
            @Override
            public String transform(String string) {
                return string.toUpperCase();
            }
        };

        StringMatcher exactMatcher = new StringMatcher() {
            @Override
            protected boolean matches(String string, int beginOffset, int endOffset) {
                return string.substring(beginOffset, endOffset).equals("CAFÉ");
            }

            @Override
            public boolean matches(String string) {
                return string.equals("CAFÉ");
            }
        };

        TransformedStringMatcher matcher = new TransformedStringMatcher(toUpperCase, exactMatcher);

        // Act & Assert
        assertTrue(matcher.matches("café"), "Should match 'café' after uppercase transformation");
        assertTrue(matcher.matches("CAFÉ"), "Should match 'CAFÉ'");
        assertFalse(matcher.matches("cafe"), "Should not match 'cafe' (without accent)");
    }

    // ========== Tests for protected matches(String, int, int) ==========
    // These tests use a test helper class to expose the protected method

    /**
     * Helper class to expose the protected matches method for testing.
     */
    private static class TestableTransformedStringMatcher extends TransformedStringMatcher {
        public TestableTransformedStringMatcher(StringFunction stringFunction, StringMatcher stringMatcher) {
            super(stringFunction, stringMatcher);
        }

        // Expose the protected method for testing
        public boolean testMatches(String string, int beginOffset, int endOffset) {
            return matches(string, beginOffset, endOffset);
        }
    }

    /**
     * Tests matches(String, int, int) with basic substring extraction.
     * Verifies that the substring is extracted and transformed before matching.
     */
    @Test
    public void testMatchesWithOffsets_basicSubstring() {
        // Arrange
        StringFunction toUpperCase = new StringFunction() {
            @Override
            public String transform(String string) {
                return string.toUpperCase();
            }
        };

        StringMatcher exactMatcher = new StringMatcher() {
            @Override
            protected boolean matches(String string, int beginOffset, int endOffset) {
                return string.substring(beginOffset, endOffset).equals("WORLD");
            }

            @Override
            public boolean matches(String string) {
                return string.equals("WORLD");
            }
        };

        TestableTransformedStringMatcher matcher = new TestableTransformedStringMatcher(toUpperCase, exactMatcher);

        // Act & Assert
        assertTrue(matcher.testMatches("hello world test", 6, 11), "Should match 'world' from position 6-11");
        assertFalse(matcher.testMatches("hello world test", 0, 5), "Should not match 'hello' from position 0-5");
        assertFalse(matcher.testMatches("hello world test", 12, 16), "Should not match 'test' from position 12-16");
    }

    /**
     * Tests matches(String, int, int) with empty substring.
     * Verifies handling of zero-length substring.
     */
    @Test
    public void testMatchesWithOffsets_emptySubstring() {
        // Arrange
        StringFunction identity = new StringFunction() {
            @Override
            public String transform(String string) {
                return string;
            }
        };

        StringMatcher emptyMatcher = new StringMatcher() {
            @Override
            protected boolean matches(String string, int beginOffset, int endOffset) {
                return string.substring(beginOffset, endOffset).isEmpty();
            }

            @Override
            public boolean matches(String string) {
                return string.isEmpty();
            }
        };

        TestableTransformedStringMatcher matcher = new TestableTransformedStringMatcher(identity, emptyMatcher);

        // Act & Assert
        assertTrue(matcher.testMatches("hello", 2, 2), "Should match empty substring at position 2-2");
        assertTrue(matcher.testMatches("test", 0, 0), "Should match empty substring at position 0-0");
        assertFalse(matcher.testMatches("hello", 0, 5), "Should not match non-empty substring");
    }

    /**
     * Tests matches(String, int, int) with single character substring.
     * Verifies extraction and transformation of single character.
     */
    @Test
    public void testMatchesWithOffsets_singleCharacter() {
        // Arrange
        StringFunction toLowerCase = new StringFunction() {
            @Override
            public String transform(String string) {
                return string.toLowerCase();
            }
        };

        StringMatcher exactMatcher = new StringMatcher() {
            @Override
            protected boolean matches(String string, int beginOffset, int endOffset) {
                return string.substring(beginOffset, endOffset).equals("x");
            }

            @Override
            public boolean matches(String string) {
                return string.equals("x");
            }
        };

        TestableTransformedStringMatcher matcher = new TestableTransformedStringMatcher(toLowerCase, exactMatcher);

        // Act & Assert
        assertTrue(matcher.testMatches("abXde", 2, 3), "Should match 'X' at position 2-3 after lowercase");
        assertTrue(matcher.testMatches("xyz", 0, 1), "Should match 'x' at position 0-1");
        assertFalse(matcher.testMatches("abcde", 2, 3), "Should not match 'c' at position 2-3");
    }

    /**
     * Tests matches(String, int, int) with full string extraction.
     * Verifies that using 0 and length extracts the entire string.
     */
    @Test
    public void testMatchesWithOffsets_fullString() {
        // Arrange
        StringFunction toUpperCase = new StringFunction() {
            @Override
            public String transform(String string) {
                return string.toUpperCase();
            }
        };

        StringMatcher exactMatcher = new StringMatcher() {
            @Override
            protected boolean matches(String string, int beginOffset, int endOffset) {
                return string.substring(beginOffset, endOffset).equals("HELLO");
            }

            @Override
            public boolean matches(String string) {
                return string.equals("HELLO");
            }
        };

        TestableTransformedStringMatcher matcher = new TestableTransformedStringMatcher(toUpperCase, exactMatcher);

        // Act & Assert
        assertTrue(matcher.testMatches("hello", 0, 5), "Should match full string 'hello'");
        assertTrue(matcher.testMatches("HELLO", 0, 5), "Should match full string 'HELLO'");
        assertFalse(matcher.testMatches("world", 0, 5), "Should not match full string 'world'");
    }

    /**
     * Tests matches(String, int, int) with transformation that adds prefix.
     * Verifies transformation is applied to substring.
     */
    @Test
    public void testMatchesWithOffsets_withPrefixTransformation() {
        // Arrange
        StringFunction addPrefix = new StringFunction() {
            @Override
            public String transform(String string) {
                return "pre_" + string;
            }
        };

        StringMatcher startsWithMatcher = new StringMatcher() {
            @Override
            protected boolean matches(String string, int beginOffset, int endOffset) {
                return string.substring(beginOffset, endOffset).startsWith("pre_");
            }

            @Override
            public boolean matches(String string) {
                return string.startsWith("pre_");
            }
        };

        TestableTransformedStringMatcher matcher = new TestableTransformedStringMatcher(addPrefix, startsWithMatcher);

        // Act & Assert
        assertTrue(matcher.testMatches("hello world", 0, 5), "Should match 'hello' with prefix");
        assertTrue(matcher.testMatches("hello world", 6, 11), "Should match 'world' with prefix");
        assertTrue(matcher.testMatches("test", 0, 4), "Should match 'test' with prefix");
    }

    /**
     * Tests matches(String, int, int) with trim transformation.
     * Verifies whitespace handling in substring transformation.
     */
    @Test
    public void testMatchesWithOffsets_withTrimTransformation() {
        // Arrange
        StringFunction trim = new StringFunction() {
            @Override
            public String transform(String string) {
                return string.trim();
            }
        };

        StringMatcher exactMatcher = new StringMatcher() {
            @Override
            protected boolean matches(String string, int beginOffset, int endOffset) {
                return string.substring(beginOffset, endOffset).equals("test");
            }

            @Override
            public boolean matches(String string) {
                return string.equals("test");
            }
        };

        TestableTransformedStringMatcher matcher = new TestableTransformedStringMatcher(trim, exactMatcher);

        // Act & Assert
        assertTrue(matcher.testMatches("  test  ", 0, 8), "Should match '  test  ' after trim");
        assertTrue(matcher.testMatches("hello   test   world", 5, 13), "Should match '   test   ' after trim");
        assertFalse(matcher.testMatches("  other  ", 0, 9), "Should not match different string");
    }

    /**
     * Tests matches(String, int, int) with complex transformation.
     * Verifies multi-step transformation on substring.
     */
    @Test
    public void testMatchesWithOffsets_withComplexTransformation() {
        // Arrange - trim then uppercase
        StringFunction complexTransform = new StringFunction() {
            @Override
            public String transform(String string) {
                return string.trim().toUpperCase();
            }
        };

        StringMatcher exactMatcher = new StringMatcher() {
            @Override
            protected boolean matches(String string, int beginOffset, int endOffset) {
                return string.substring(beginOffset, endOffset).equals("HELLO");
            }

            @Override
            public boolean matches(String string) {
                return string.equals("HELLO");
            }
        };

        TestableTransformedStringMatcher matcher = new TestableTransformedStringMatcher(complexTransform, exactMatcher);

        // Act & Assert
        assertTrue(matcher.testMatches("  hello  ", 0, 9), "Should match '  hello  ' after trim and uppercase");
        assertTrue(matcher.testMatches("test   hello   world", 4, 13), "Should match '   hello   ' after transformation");
        assertFalse(matcher.testMatches("  world  ", 0, 9), "Should not match different string");
    }

    /**
     * Tests matches(String, int, int) with substring at start of string.
     * Verifies extraction from beginning.
     */
    @Test
    public void testMatchesWithOffsets_substringAtStart() {
        // Arrange
        StringFunction toLowerCase = new StringFunction() {
            @Override
            public String transform(String string) {
                return string.toLowerCase();
            }
        };

        StringMatcher exactMatcher = new StringMatcher() {
            @Override
            protected boolean matches(String string, int beginOffset, int endOffset) {
                return string.substring(beginOffset, endOffset).equals("hello");
            }

            @Override
            public boolean matches(String string) {
                return string.equals("hello");
            }
        };

        TestableTransformedStringMatcher matcher = new TestableTransformedStringMatcher(toLowerCase, exactMatcher);

        // Act & Assert
        assertTrue(matcher.testMatches("HELLO world", 0, 5), "Should match 'HELLO' at start");
        assertTrue(matcher.testMatches("hello world", 0, 5), "Should match 'hello' at start");
        assertFalse(matcher.testMatches("world hello", 0, 5), "Should not match 'world' at start");
    }

    /**
     * Tests matches(String, int, int) with substring at end of string.
     * Verifies extraction from end.
     */
    @Test
    public void testMatchesWithOffsets_substringAtEnd() {
        // Arrange
        StringFunction toUpperCase = new StringFunction() {
            @Override
            public String transform(String string) {
                return string.toUpperCase();
            }
        };

        StringMatcher exactMatcher = new StringMatcher() {
            @Override
            protected boolean matches(String string, int beginOffset, int endOffset) {
                return string.substring(beginOffset, endOffset).equals("WORLD");
            }

            @Override
            public boolean matches(String string) {
                return string.equals("WORLD");
            }
        };

        TestableTransformedStringMatcher matcher = new TestableTransformedStringMatcher(toUpperCase, exactMatcher);

        // Act & Assert
        assertTrue(matcher.testMatches("hello world", 6, 11), "Should match 'world' at end");
        assertTrue(matcher.testMatches("test WORLD", 5, 10), "Should match 'WORLD' at end");
        assertFalse(matcher.testMatches("world hello", 6, 11), "Should not match 'hello' at end");
    }

    /**
     * Tests matches(String, int, int) with substring in middle.
     * Verifies extraction from middle of string.
     */
    @Test
    public void testMatchesWithOffsets_substringInMiddle() {
        // Arrange
        StringFunction toLowerCase = new StringFunction() {
            @Override
            public String transform(String string) {
                return string.toLowerCase();
            }
        };

        StringMatcher exactMatcher = new StringMatcher() {
            @Override
            protected boolean matches(String string, int beginOffset, int endOffset) {
                return string.substring(beginOffset, endOffset).equals("middle");
            }

            @Override
            public boolean matches(String string) {
                return string.equals("middle");
            }
        };

        TestableTransformedStringMatcher matcher = new TestableTransformedStringMatcher(toLowerCase, exactMatcher);

        // Act & Assert
        assertTrue(matcher.testMatches("start MIDDLE end", 6, 12), "Should match 'MIDDLE' in middle");
        assertTrue(matcher.testMatches("a middle b", 2, 8), "Should match 'middle' in middle");
        assertFalse(matcher.testMatches("start other end", 6, 11), "Should not match different middle string");
    }

    /**
     * Tests matches(String, int, int) with removal of special characters.
     * Verifies transformation that filters characters.
     */
    @Test
    public void testMatchesWithOffsets_removeSpecialChars() {
        // Arrange
        StringFunction removeSpecialChars = new StringFunction() {
            @Override
            public String transform(String string) {
                return string.replaceAll("[^a-zA-Z0-9]", "");
            }
        };

        StringMatcher exactMatcher = new StringMatcher() {
            @Override
            protected boolean matches(String string, int beginOffset, int endOffset) {
                return string.substring(beginOffset, endOffset).equals("abc123");
            }

            @Override
            public boolean matches(String string) {
                return string.equals("abc123");
            }
        };

        TestableTransformedStringMatcher matcher = new TestableTransformedStringMatcher(removeSpecialChars, exactMatcher);

        // Act & Assert
        assertTrue(matcher.testMatches("start a-b-c-1-2-3 end", 6, 17), "Should match 'a-b-c-1-2-3' after removing special chars");
        assertTrue(matcher.testMatches("prefix abc!@#123 suffix", 7, 16), "Should match 'abc!@#123' after removing special chars");
        assertFalse(matcher.testMatches("start xyz789 end", 6, 12), "Should not match different string");
    }

    /**
     * Tests matches(String, int, int) with reverse transformation.
     * Verifies string reversal on substring.
     */
    @Test
    public void testMatchesWithOffsets_reverseTransformation() {
        // Arrange
        StringFunction reverse = new StringFunction() {
            @Override
            public String transform(String string) {
                return new StringBuilder(string).reverse().toString();
            }
        };

        StringMatcher exactMatcher = new StringMatcher() {
            @Override
            protected boolean matches(String string, int beginOffset, int endOffset) {
                return string.substring(beginOffset, endOffset).equals("olleh");
            }

            @Override
            public boolean matches(String string) {
                return string.equals("olleh");
            }
        };

        TestableTransformedStringMatcher matcher = new TestableTransformedStringMatcher(reverse, exactMatcher);

        // Act & Assert
        assertTrue(matcher.testMatches("start hello end", 6, 11), "Should match 'hello' reversed to 'olleh'");
        assertFalse(matcher.testMatches("start olleh end", 6, 11), "Should not match 'olleh' reversed to 'hello'");
        assertFalse(matcher.testMatches("start world end", 6, 11), "Should not match 'world' reversed");
    }

    /**
     * Tests matches(String, int, int) with length-based matcher.
     * Verifies length checking after transformation.
     */
    @Test
    public void testMatchesWithOffsets_lengthBasedMatcher() {
        // Arrange
        StringFunction identity = new StringFunction() {
            @Override
            public String transform(String string) {
                return string;
            }
        };

        StringMatcher lengthMatcher = new StringMatcher() {
            @Override
            protected boolean matches(String string, int beginOffset, int endOffset) {
                return string.substring(beginOffset, endOffset).length() == 5;
            }

            @Override
            public boolean matches(String string) {
                return string.length() == 5;
            }
        };

        TestableTransformedStringMatcher matcher = new TestableTransformedStringMatcher(identity, lengthMatcher);

        // Act & Assert
        assertTrue(matcher.testMatches("hello world", 0, 5), "Should match substring of length 5");
        assertTrue(matcher.testMatches("hello world", 6, 11), "Should match substring of length 5");
        assertFalse(matcher.testMatches("hello world", 0, 3), "Should not match substring of length 3");
        assertFalse(matcher.testMatches("hello world", 0, 11), "Should not match substring of length 11");
    }

    /**
     * Tests matches(String, int, int) with contains check.
     * Verifies substring matching in transformed result.
     */
    @Test
    public void testMatchesWithOffsets_containsMatcher() {
        // Arrange
        StringFunction toLowerCase = new StringFunction() {
            @Override
            public String transform(String string) {
                return string.toLowerCase();
            }
        };

        StringMatcher containsMatcher = new StringMatcher() {
            @Override
            protected boolean matches(String string, int beginOffset, int endOffset) {
                return string.substring(beginOffset, endOffset).contains("test");
            }

            @Override
            public boolean matches(String string) {
                return string.contains("test");
            }
        };

        TestableTransformedStringMatcher matcher = new TestableTransformedStringMatcher(toLowerCase, containsMatcher);

        // Act & Assert
        assertTrue(matcher.testMatches("prefix TEST suffix", 7, 11), "Should match 'TEST' containing 'test' after lowercase");
        assertTrue(matcher.testMatches("start mytesting end", 6, 15), "Should match 'mytesting' containing 'test'");
        assertFalse(matcher.testMatches("hello world", 0, 5), "Should not match 'hello' without 'test'");
    }

    /**
     * Tests matches(String, int, int) with numeric extraction.
     * Verifies digit extraction from substring.
     */
    @Test
    public void testMatchesWithOffsets_numericExtraction() {
        // Arrange
        StringFunction extractDigits = new StringFunction() {
            @Override
            public String transform(String string) {
                return string.replaceAll("[^0-9]", "");
            }
        };

        StringMatcher exactMatcher = new StringMatcher() {
            @Override
            protected boolean matches(String string, int beginOffset, int endOffset) {
                return string.substring(beginOffset, endOffset).equals("123");
            }

            @Override
            public boolean matches(String string) {
                return string.equals("123");
            }
        };

        TestableTransformedStringMatcher matcher = new TestableTransformedStringMatcher(extractDigits, exactMatcher);

        // Act & Assert
        assertTrue(matcher.testMatches("start abc123def end", 6, 15), "Should match 'abc123def' after extracting digits");
        assertTrue(matcher.testMatches("prefix 1-2-3 suffix", 7, 12), "Should match '1-2-3' after extracting digits");
        assertFalse(matcher.testMatches("start 456 end", 6, 9), "Should not match different digits");
    }

    /**
     * Tests matches(String, int, int) is deterministic.
     * Verifies same input produces same output.
     */
    @Test
    public void testMatchesWithOffsets_isDeterministic() {
        // Arrange
        StringFunction toUpperCase = new StringFunction() {
            @Override
            public String transform(String string) {
                return string.toUpperCase();
            }
        };

        StringMatcher exactMatcher = new StringMatcher() {
            @Override
            protected boolean matches(String string, int beginOffset, int endOffset) {
                return string.substring(beginOffset, endOffset).equals("TEST");
            }

            @Override
            public boolean matches(String string) {
                return string.equals("TEST");
            }
        };

        TestableTransformedStringMatcher matcher = new TestableTransformedStringMatcher(toUpperCase, exactMatcher);

        // Act
        boolean result1 = matcher.testMatches("hello test world", 6, 10);
        boolean result2 = matcher.testMatches("hello test world", 6, 10);
        boolean result3 = matcher.testMatches("hello test world", 6, 10);

        // Assert
        assertTrue(result1, "First call should match");
        assertTrue(result2, "Second call should match");
        assertTrue(result3, "Third call should match");
        assertEquals(result1, result2, "Results should be consistent");
        assertEquals(result2, result3, "Results should be consistent");
    }

    /**
     * Tests matches(String, int, int) with Unicode characters.
     * Verifies Unicode handling in substring extraction and transformation.
     */
    @Test
    public void testMatchesWithOffsets_withUnicodeCharacters() {
        // Arrange
        StringFunction toUpperCase = new StringFunction() {
            @Override
            public String transform(String string) {
                return string.toUpperCase();
            }
        };

        StringMatcher exactMatcher = new StringMatcher() {
            @Override
            protected boolean matches(String string, int beginOffset, int endOffset) {
                return string.substring(beginOffset, endOffset).equals("CAFÉ");
            }

            @Override
            public boolean matches(String string) {
                return string.equals("CAFÉ");
            }
        };

        TestableTransformedStringMatcher matcher = new TestableTransformedStringMatcher(toUpperCase, exactMatcher);

        // Act & Assert
        assertTrue(matcher.testMatches("start café end", 6, 10), "Should match 'café' after uppercase");
        assertTrue(matcher.testMatches("prefix CAFÉ suffix", 7, 11), "Should match 'CAFÉ'");
        assertFalse(matcher.testMatches("start cafe end", 6, 10), "Should not match 'cafe' without accent");
    }

    /**
     * Tests matches(String, int, int) with overlapping substrings.
     * Verifies that different offsets produce different results.
     */
    @Test
    public void testMatchesWithOffsets_overlappingSubstrings() {
        // Arrange
        StringFunction identity = new StringFunction() {
            @Override
            public String transform(String string) {
                return string;
            }
        };

        StringMatcher exactMatcher = new StringMatcher() {
            @Override
            protected boolean matches(String string, int beginOffset, int endOffset) {
                return string.substring(beginOffset, endOffset).equals("test");
            }

            @Override
            public boolean matches(String string) {
                return string.equals("test");
            }
        };

        TestableTransformedStringMatcher matcher = new TestableTransformedStringMatcher(identity, exactMatcher);

        // Act & Assert
        String input = "testtesttest";
        assertTrue(matcher.testMatches(input, 0, 4), "Should match first 'test'");
        assertTrue(matcher.testMatches(input, 4, 8), "Should match second 'test'");
        assertTrue(matcher.testMatches(input, 8, 12), "Should match third 'test'");
        assertFalse(matcher.testMatches(input, 1, 5), "Should not match 'estt'");
    }

    /**
     * Tests matches(String, int, int) with transformation that changes length.
     * Verifies transformation can expand or shrink the substring.
     */
    @Test
    public void testMatchesWithOffsets_transformationChangesLength() {
        // Arrange - transformation that doubles the string
        StringFunction doubleString = new StringFunction() {
            @Override
            public String transform(String string) {
                return string + string;
            }
        };

        StringMatcher exactMatcher = new StringMatcher() {
            @Override
            protected boolean matches(String string, int beginOffset, int endOffset) {
                return string.substring(beginOffset, endOffset).equals("hihi");
            }

            @Override
            public boolean matches(String string) {
                return string.equals("hihi");
            }
        };

        TestableTransformedStringMatcher matcher = new TestableTransformedStringMatcher(doubleString, exactMatcher);

        // Act & Assert
        assertTrue(matcher.testMatches("start hi end", 6, 8), "Should match 'hi' doubled to 'hihi'");
        assertFalse(matcher.testMatches("start hello end", 6, 11), "Should not match 'hello' doubled");
    }

    /**
     * Tests matches(String, int, int) with always true matcher.
     * Verifies any substring matches when matcher accepts all.
     */
    @Test
    public void testMatchesWithOffsets_alwaysTrueMatcher() {
        // Arrange
        StringFunction toUpperCase = new StringFunction() {
            @Override
            public String transform(String string) {
                return string.toUpperCase();
            }
        };

        StringMatcher alwaysTrue = new StringMatcher() {
            @Override
            protected boolean matches(String string, int beginOffset, int endOffset) {
                return true;
            }

            @Override
            public boolean matches(String string) {
                return true;
            }
        };

        TestableTransformedStringMatcher matcher = new TestableTransformedStringMatcher(toUpperCase, alwaysTrue);

        // Act & Assert
        assertTrue(matcher.testMatches("hello world", 0, 5), "Should match any substring");
        assertTrue(matcher.testMatches("hello world", 6, 11), "Should match any substring");
        assertTrue(matcher.testMatches("test", 0, 4), "Should match any substring");
        assertTrue(matcher.testMatches("x", 0, 1), "Should match any substring");
    }

    /**
     * Tests matches(String, int, int) with always false matcher.
     * Verifies no substring matches when matcher rejects all.
     */
    @Test
    public void testMatchesWithOffsets_alwaysFalseMatcher() {
        // Arrange
        StringFunction toLowerCase = new StringFunction() {
            @Override
            public String transform(String string) {
                return string.toLowerCase();
            }
        };

        StringMatcher alwaysFalse = new StringMatcher() {
            @Override
            protected boolean matches(String string, int beginOffset, int endOffset) {
                return false;
            }

            @Override
            public boolean matches(String string) {
                return false;
            }
        };

        TestableTransformedStringMatcher matcher = new TestableTransformedStringMatcher(toLowerCase, alwaysFalse);

        // Act & Assert
        assertFalse(matcher.testMatches("hello world", 0, 5), "Should not match any substring");
        assertFalse(matcher.testMatches("hello world", 6, 11), "Should not match any substring");
        assertFalse(matcher.testMatches("test", 0, 4), "Should not match any substring");
    }
}
