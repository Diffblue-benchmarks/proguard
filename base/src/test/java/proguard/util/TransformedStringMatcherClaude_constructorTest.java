package proguard.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for {@link TransformedStringMatcher} constructor.
 * Tests the constructor: TransformedStringMatcher(StringFunction, StringMatcher)
 */
public class TransformedStringMatcherClaude_constructorTest {

    /**
     * Tests constructor with valid StringFunction and StringMatcher parameters.
     * Verifies that the constructed object can be used for matching operations.
     */
    @Test
    public void testConstructor_withValidParameters() {
        // Arrange - Create simple implementations
        StringFunction toUpperCaseFunction = new StringFunction() {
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

        // Act - Construct the TransformedStringMatcher
        TransformedStringMatcher matcher = new TransformedStringMatcher(toUpperCaseFunction, exactMatcher);

        // Assert - Verify the matcher works correctly
        assertNotNull(matcher, "Constructed matcher should not be null");
        assertTrue(matcher.matches("hello"), "Should match 'hello' after transformation to 'HELLO'");
        assertTrue(matcher.matches("HELLO"), "Should match 'HELLO'");
        assertFalse(matcher.matches("world"), "Should not match 'world' (transforms to 'WORLD')");
    }

    /**
     * Tests constructor creates a functional matcher that applies transformation before matching.
     * Verifies the transformation is applied correctly.
     */
    @Test
    public void testConstructor_transformationIsApplied() {
        // Arrange - Create a function that adds prefix
        StringFunction prefixFunction = new StringFunction() {
            @Override
            public String transform(String string) {
                return "prefix_" + string;
            }
        };

        // Matcher that checks for prefix
        StringMatcher prefixMatcher = new StringMatcher() {
            @Override
            protected boolean matches(String string, int beginOffset, int endOffset) {
                return string.substring(beginOffset, endOffset).startsWith("prefix_");
            }

            @Override
            public boolean matches(String string) {
                return string.startsWith("prefix_");
            }
        };

        // Act
        TransformedStringMatcher matcher = new TransformedStringMatcher(prefixFunction, prefixMatcher);

        // Assert - The transformation should be applied
        assertTrue(matcher.matches("test"), "Should match 'test' after transformation to 'prefix_test'");
        assertTrue(matcher.matches("anything"), "Should match any string after prefix is added");
    }

    /**
     * Tests constructor with identity transformation (no-op function).
     * Verifies that the matcher works correctly without transformation.
     */
    @Test
    public void testConstructor_withIdentityTransformation() {
        // Arrange - Identity function returns string unchanged
        StringFunction identityFunction = new StringFunction() {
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

        // Act
        TransformedStringMatcher matcher = new TransformedStringMatcher(identityFunction, exactMatcher);

        // Assert - Should behave like the underlying matcher
        assertTrue(matcher.matches("test"), "Should match 'test'");
        assertFalse(matcher.matches("TEST"), "Should not match 'TEST' (case-sensitive)");
    }

    /**
     * Tests constructor with a transformation that can return empty string.
     * Verifies edge case handling.
     */
    @Test
    public void testConstructor_transformationReturnsEmptyString() {
        // Arrange - Function that always returns empty string
        StringFunction emptyFunction = new StringFunction() {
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

        // Act
        TransformedStringMatcher matcher = new TransformedStringMatcher(emptyFunction, emptyMatcher);

        // Assert - All inputs should transform to empty string and match
        assertTrue(matcher.matches("anything"), "Any string should match when transformed to empty");
        assertTrue(matcher.matches("test"), "Should match as transformation returns empty");
    }

    /**
     * Tests constructor with substring matching functionality.
     * Verifies that the protected matches(String, int, int) method works correctly.
     */
    @Test
    public void testConstructor_withSubstringMatching() {
        // Arrange - Function that converts to lowercase
        StringFunction toLowerFunction = new StringFunction() {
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

        // Act
        TransformedStringMatcher matcher = new TransformedStringMatcher(toLowerFunction, exactMatcher);

        // Assert - Test with different cases
        assertTrue(matcher.matches("test"), "Should match lowercase 'test'");
        assertTrue(matcher.matches("TEST"), "Should match uppercase 'TEST' after transformation");
        assertTrue(matcher.matches("TeSt"), "Should match mixed case after transformation");
        assertFalse(matcher.matches("other"), "Should not match different string");
    }

    /**
     * Tests constructor with a complex transformation (multiple operations).
     * Verifies that complex transformations work correctly.
     */
    @Test
    public void testConstructor_withComplexTransformation() {
        // Arrange - Function that trims and converts to uppercase
        StringFunction complexFunction = new StringFunction() {
            @Override
            public String transform(String string) {
                return string.trim().toUpperCase();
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

        // Act
        TransformedStringMatcher matcher = new TransformedStringMatcher(complexFunction, exactMatcher);

        // Assert
        assertTrue(matcher.matches("  test  "), "Should match '  test  ' after trim and uppercase");
        assertTrue(matcher.matches("test"), "Should match 'test' after uppercase");
        assertTrue(matcher.matches("TEST"), "Should match 'TEST'");
        assertFalse(matcher.matches("  other  "), "Should not match different string");
    }

    /**
     * Tests constructor with a matcher that always returns true.
     * Verifies that any transformation works with an accepting matcher.
     */
    @Test
    public void testConstructor_withAlwaysMatchingMatcher() {
        // Arrange - Any transformation
        StringFunction reverseFunction = new StringFunction() {
            @Override
            public String transform(String string) {
                return new StringBuilder(string).reverse().toString();
            }
        };

        StringMatcher alwaysMatcher = new StringMatcher() {
            @Override
            protected boolean matches(String string, int beginOffset, int endOffset) {
                return true;
            }

            @Override
            public boolean matches(String string) {
                return true;
            }
        };

        // Act
        TransformedStringMatcher matcher = new TransformedStringMatcher(reverseFunction, alwaysMatcher);

        // Assert - Should always match regardless of input
        assertTrue(matcher.matches("hello"), "Should match any string");
        assertTrue(matcher.matches(""), "Should match empty string");
        assertTrue(matcher.matches("anything"), "Should match any input");
    }

    /**
     * Tests constructor with a matcher that always returns false.
     * Verifies that no string matches with a rejecting matcher.
     */
    @Test
    public void testConstructor_withNeverMatchingMatcher() {
        // Arrange - Any transformation
        StringFunction toUpperFunction = new StringFunction() {
            @Override
            public String transform(String string) {
                return string.toUpperCase();
            }
        };

        StringMatcher neverMatcher = new StringMatcher() {
            @Override
            protected boolean matches(String string, int beginOffset, int endOffset) {
                return false;
            }

            @Override
            public boolean matches(String string) {
                return false;
            }
        };

        // Act
        TransformedStringMatcher matcher = new TransformedStringMatcher(toUpperFunction, neverMatcher);

        // Assert - Should never match any input
        assertFalse(matcher.matches("hello"), "Should not match any string");
        assertFalse(matcher.matches(""), "Should not match empty string");
        assertFalse(matcher.matches("HELLO"), "Should not match any input");
    }

    /**
     * Tests constructor instantiation is successful.
     * Basic test to verify the object can be created.
     */
    @Test
    public void testConstructor_objectCreation() {
        // Arrange - Minimal implementations
        StringFunction function = new StringFunction() {
            @Override
            public String transform(String string) {
                return string;
            }
        };

        StringMatcher matcher = new StringMatcher() {
            @Override
            protected boolean matches(String string, int beginOffset, int endOffset) {
                return true;
            }

            @Override
            public boolean matches(String string) {
                return true;
            }
        };

        // Act
        TransformedStringMatcher transformedMatcher = new TransformedStringMatcher(function, matcher);

        // Assert
        assertNotNull(transformedMatcher, "Constructor should create a non-null object");
        assertTrue(transformedMatcher instanceof StringMatcher,
                "Created object should be an instance of StringMatcher");
        assertTrue(transformedMatcher instanceof TransformedStringMatcher,
                "Created object should be an instance of TransformedStringMatcher");
    }

    /**
     * Tests constructor with transformation that handles special characters.
     * Verifies proper handling of special characters in transformation.
     */
    @Test
    public void testConstructor_withSpecialCharacterTransformation() {
        // Arrange - Function that removes special characters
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

        // Act
        TransformedStringMatcher matcher = new TransformedStringMatcher(removeSpecialChars, alphanumericMatcher);

        // Assert
        assertTrue(matcher.matches("hello123"), "Should match alphanumeric string");
        assertTrue(matcher.matches("hello-1-2-3"), "Should match after removing dashes");
        assertTrue(matcher.matches("hello!@#123"), "Should match after removing special chars");
        assertFalse(matcher.matches("hello"), "Should not match without numbers");
    }
}
