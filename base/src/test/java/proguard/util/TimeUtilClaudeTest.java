package proguard.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for {@link TimeUtil}.
 * Tests all methods with focus on branch and condition coverage.
 */
public class TimeUtilClaudeTest {

    // ========== Tests for constructor ==========

    /**
     * Tests that TimeUtil can be instantiated.
     * The class has an implicit default constructor.
     */
    @Test
    public void testConstructor() {
        // Act
        TimeUtil timeUtil = new TimeUtil();

        // Assert
        assertNotNull(timeUtil, "TimeUtil instance should not be null");
    }

    // ========== Tests for millisecondsToMinSecReadable(int) ==========

    /**
     * Tests millisecondsToMinSecReadable with zero milliseconds.
     * Should return "0:0.0 (m:s.ms)".
     */
    @Test
    public void testMillisecondsToMinSecReadable_Zero() {
        // Act
        String result = TimeUtil.millisecondsToMinSecReadable(0);

        // Assert
        assertEquals("0:0.0 (m:s.ms)", result,
                "Zero milliseconds should return 0:0.0");
    }

    /**
     * Tests millisecondsToMinSecReadable with only milliseconds (less than 1 second).
     * Example: 500ms should return "0:0.500 (m:s.ms)".
     */
    @Test
    public void testMillisecondsToMinSecReadable_OnlyMilliseconds() {
        // Act
        String result = TimeUtil.millisecondsToMinSecReadable(500);

        // Assert
        assertEquals("0:0.500 (m:s.ms)", result,
                "500 milliseconds should return 0:0.500");
    }

    /**
     * Tests millisecondsToMinSecReadable with exactly 1 second.
     * Should return "0:1.0 (m:s.ms)".
     */
    @Test
    public void testMillisecondsToMinSecReadable_ExactlyOneSecond() {
        // Act
        String result = TimeUtil.millisecondsToMinSecReadable(1000);

        // Assert
        assertEquals("0:1.0 (m:s.ms)", result,
                "1000 milliseconds should return 0:1.0");
    }

    /**
     * Tests millisecondsToMinSecReadable with seconds and milliseconds.
     * Example: 1234ms should return "0:1.234 (m:s.ms)".
     */
    @Test
    public void testMillisecondsToMinSecReadable_SecondsAndMilliseconds() {
        // Act
        String result = TimeUtil.millisecondsToMinSecReadable(1234);

        // Assert
        assertEquals("0:1.234 (m:s.ms)", result,
                "1234 milliseconds should return 0:1.234");
    }

    /**
     * Tests millisecondsToMinSecReadable with exactly 1 minute.
     * Should return "1:0.0 (m:s.ms)".
     */
    @Test
    public void testMillisecondsToMinSecReadable_ExactlyOneMinute() {
        // Act
        String result = TimeUtil.millisecondsToMinSecReadable(60000);

        // Assert
        assertEquals("1:0.0 (m:s.ms)", result,
                "60000 milliseconds should return 1:0.0");
    }

    /**
     * Tests millisecondsToMinSecReadable with minutes, seconds, and milliseconds.
     * Example: 65432ms (1m 5s 432ms) should return "1:5.432 (m:s.ms)".
     */
    @Test
    public void testMillisecondsToMinSecReadable_MinutesSecondsMilliseconds() {
        // Act
        String result = TimeUtil.millisecondsToMinSecReadable(65432);

        // Assert
        assertEquals("1:5.432 (m:s.ms)", result,
                "65432 milliseconds should return 1:5.432");
    }

    /**
     * Tests millisecondsToMinSecReadable with multiple minutes.
     * Example: 125000ms (2m 5s 0ms) should return "2:5.0 (m:s.ms)".
     */
    @Test
    public void testMillisecondsToMinSecReadable_MultipleMinutes() {
        // Act
        String result = TimeUtil.millisecondsToMinSecReadable(125000);

        // Assert
        assertEquals("2:5.0 (m:s.ms)", result,
                "125000 milliseconds should return 2:5.0");
    }

    /**
     * Tests millisecondsToMinSecReadable with seconds at the boundary (59 seconds).
     * Example: 59999ms should return "0:59.999 (m:s.ms)".
     */
    @Test
    public void testMillisecondsToMinSecReadable_MaxSecondsBeforeMinute() {
        // Act
        String result = TimeUtil.millisecondsToMinSecReadable(59999);

        // Assert
        assertEquals("0:59.999 (m:s.ms)", result,
                "59999 milliseconds should return 0:59.999");
    }

    /**
     * Tests millisecondsToMinSecReadable with a large time value.
     * Example: 3661234ms (61m 1s 234ms) should return "61:1.234 (m:s.ms)".
     */
    @Test
    public void testMillisecondsToMinSecReadable_LargeValue() {
        // Act
        String result = TimeUtil.millisecondsToMinSecReadable(3661234);

        // Assert
        assertEquals("61:1.234 (m:s.ms)", result,
                "3661234 milliseconds should return 61:1.234");
    }

    /**
     * Tests millisecondsToMinSecReadable with exactly 60 seconds (should roll over to 1 minute).
     * Example: 60000ms should return "1:0.0 (m:s.ms)".
     */
    @Test
    public void testMillisecondsToMinSecReadable_SixtySeconds() {
        // Act
        String result = TimeUtil.millisecondsToMinSecReadable(60000);

        // Assert
        assertEquals("1:0.0 (m:s.ms)", result,
                "60000 milliseconds should return 1:0.0");
    }

    /**
     * Tests millisecondsToMinSecReadable with exactly 2 minutes.
     * Example: 120000ms should return "2:0.0 (m:s.ms)".
     */
    @Test
    public void testMillisecondsToMinSecReadable_ExactlyTwoMinutes() {
        // Act
        String result = TimeUtil.millisecondsToMinSecReadable(120000);

        // Assert
        assertEquals("2:0.0 (m:s.ms)", result,
                "120000 milliseconds should return 2:0.0");
    }

    /**
     * Tests millisecondsToMinSecReadable with a value at 1 millisecond.
     * Example: 1ms should return "0:0.1 (m:s.ms)".
     */
    @Test
    public void testMillisecondsToMinSecReadable_OneMillisecond() {
        // Act
        String result = TimeUtil.millisecondsToMinSecReadable(1);

        // Assert
        assertEquals("0:0.1 (m:s.ms)", result,
                "1 millisecond should return 0:0.1");
    }

    /**
     * Tests millisecondsToMinSecReadable with a value just under 1 minute.
     * Example: 59000ms should return "0:59.0 (m:s.ms)".
     */
    @Test
    public void testMillisecondsToMinSecReadable_JustUnderOneMinute() {
        // Act
        String result = TimeUtil.millisecondsToMinSecReadable(59000);

        // Assert
        assertEquals("0:59.0 (m:s.ms)", result,
                "59000 milliseconds should return 0:59.0");
    }

    /**
     * Tests millisecondsToMinSecReadable with a value just over 1 minute.
     * Example: 60001ms should return "1:0.1 (m:s.ms)".
     */
    @Test
    public void testMillisecondsToMinSecReadable_JustOverOneMinute() {
        // Act
        String result = TimeUtil.millisecondsToMinSecReadable(60001);

        // Assert
        assertEquals("1:0.1 (m:s.ms)", result,
                "60001 milliseconds should return 1:0.1");
    }

    /**
     * Tests millisecondsToMinSecReadable with exactly 999 milliseconds.
     * Example: 999ms should return "0:0.999 (m:s.ms)".
     */
    @Test
    public void testMillisecondsToMinSecReadable_MaxMilliseconds() {
        // Act
        String result = TimeUtil.millisecondsToMinSecReadable(999);

        // Assert
        assertEquals("0:0.999 (m:s.ms)", result,
                "999 milliseconds should return 0:0.999");
    }

    /**
     * Tests millisecondsToMinSecReadable with a typical time value.
     * Example: 12345ms (12s 345ms) should return "0:12.345 (m:s.ms)".
     */
    @Test
    public void testMillisecondsToMinSecReadable_TypicalValue() {
        // Act
        String result = TimeUtil.millisecondsToMinSecReadable(12345);

        // Assert
        assertEquals("0:12.345 (m:s.ms)", result,
                "12345 milliseconds should return 0:12.345");
    }

    /**
     * Tests millisecondsToMinSecReadable with a large number of minutes.
     * Example: 6000000ms (100m 0s 0ms) should return "100:0.0 (m:s.ms)".
     */
    @Test
    public void testMillisecondsToMinSecReadable_HundredMinutes() {
        // Act
        String result = TimeUtil.millisecondsToMinSecReadable(6000000);

        // Assert
        assertEquals("100:0.0 (m:s.ms)", result,
                "6000000 milliseconds should return 100:0.0");
    }

    /**
     * Tests millisecondsToMinSecReadable with exactly 10 minutes.
     * Example: 600000ms should return "10:0.0 (m:s.ms)".
     */
    @Test
    public void testMillisecondsToMinSecReadable_TenMinutes() {
        // Act
        String result = TimeUtil.millisecondsToMinSecReadable(600000);

        // Assert
        assertEquals("10:0.0 (m:s.ms)", result,
                "600000 milliseconds should return 10:0.0");
    }

    /**
     * Tests millisecondsToMinSecReadable with a value that includes all components.
     * Example: 123456ms (2m 3s 456ms) should return "2:3.456 (m:s.ms)".
     */
    @Test
    public void testMillisecondsToMinSecReadable_AllComponentsPresent() {
        // Act
        String result = TimeUtil.millisecondsToMinSecReadable(123456);

        // Assert
        assertEquals("2:3.456 (m:s.ms)", result,
                "123456 milliseconds should return 2:3.456");
    }

    /**
     * Tests millisecondsToMinSecReadable with seconds that are exactly 30 (mid-range).
     * Example: 30000ms should return "0:30.0 (m:s.ms)".
     */
    @Test
    public void testMillisecondsToMinSecReadable_ThirtySeconds() {
        // Act
        String result = TimeUtil.millisecondsToMinSecReadable(30000);

        // Assert
        assertEquals("0:30.0 (m:s.ms)", result,
                "30000 milliseconds should return 0:30.0");
    }

    /**
     * Tests millisecondsToMinSecReadable with value where seconds exceed 60.
     * The modulo operation should ensure seconds are in range 0-59.
     * Example: 119999ms (1m 59s 999ms) should return "1:59.999 (m:s.ms)".
     */
    @Test
    public void testMillisecondsToMinSecReadable_SecondsModulo() {
        // Act
        String result = TimeUtil.millisecondsToMinSecReadable(119999);

        // Assert
        assertEquals("1:59.999 (m:s.ms)", result,
                "119999 milliseconds should return 1:59.999");
    }

    /**
     * Tests millisecondsToMinSecReadable verifying the format is always consistent.
     */
    @Test
    public void testMillisecondsToMinSecReadable_FormatConsistency() {
        // Act
        String result = TimeUtil.millisecondsToMinSecReadable(5000);

        // Assert
        assertTrue(result.endsWith(" (m:s.ms)"), "Result should end with format description");
        assertTrue(result.contains(":"), "Result should contain colon separator");
        assertTrue(result.contains("."), "Result should contain decimal point");
    }

    /**
     * Tests millisecondsToMinSecReadable with Integer.MAX_VALUE.
     * This tests the upper boundary of int input.
     */
    @Test
    public void testMillisecondsToMinSecReadable_MaxInteger() {
        // Act
        String result = TimeUtil.millisecondsToMinSecReadable(Integer.MAX_VALUE);

        // Assert
        assertNotNull(result, "Result should not be null");
        assertTrue(result.endsWith(" (m:s.ms)"), "Result should have correct format");

        // Manual calculation: Integer.MAX_VALUE = 2147483647
        // m = 2147483647 / 60000 = 35791
        // remaining = 2147483647 % 60000 = 23647
        // s = 23647 / 1000 = 23 (with modulo 60 = 23)
        // ms = 23647 % 1000 = 647
        assertEquals("35791:23.647 (m:s.ms)", result);
    }

    /**
     * Tests millisecondsToMinSecReadable with a negative value.
     * While not typical, the method should handle negative inputs.
     * This tests behavior with unexpected input.
     */
    @Test
    public void testMillisecondsToMinSecReadable_NegativeValue() {
        // Act
        String result = TimeUtil.millisecondsToMinSecReadable(-1000);

        // Assert
        assertNotNull(result, "Result should not be null even for negative input");
        assertTrue(result.endsWith(" (m:s.ms)"), "Result should have correct format");

        // The calculation with -1000:
        // ms = -1000 % 1000 = 0 (in Java, sign of result matches dividend)
        // s = ((-1000 - 0) / 1000) % 60 = -1 % 60 = -1
        // m = -1000 / 60000 = 0
        assertEquals("0:-1.0 (m:s.ms)", result);
    }

    /**
     * Tests millisecondsToMinSecReadable with a small negative value.
     * Example: -1ms should show how the calculation handles negative ms.
     */
    @Test
    public void testMillisecondsToMinSecReadable_NegativeOneMillisecond() {
        // Act
        String result = TimeUtil.millisecondsToMinSecReadable(-1);

        // Assert
        assertNotNull(result, "Result should not be null");
        // -1 % 1000 = -1, ((-1 - (-1)) / 1000) % 60 = 0, -1 / 60000 = 0
        assertEquals("0:0.-1 (m:s.ms)", result);
    }
}
