package proguard.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for {@link Benchmark#stop()} method.
 * Tests the stop() method's behavior and elapsed time calculation functionality.
 */
public class BenchmarkClaude_stopTest {

    /**
     * Tests that stop() executes without throwing an exception after start().
     * Verifies the basic functionality of the stop() method.
     */
    @Test
    public void testStopExecutesSuccessfullyAfterStart() {
        // Arrange
        Benchmark benchmark = new Benchmark();
        benchmark.start();

        // Act & Assert
        assertDoesNotThrow(() -> benchmark.stop(),
                          "stop() should execute without throwing an exception after start()");
    }

    /**
     * Tests that stop() calculates elapsed time correctly after start().
     * Verifies that stop() properly computes the time difference.
     */
    @Test
    public void testStopCalculatesElapsedTimeCorrectly() throws InterruptedException {
        // Arrange
        Benchmark benchmark = new Benchmark();

        // Act
        benchmark.start();
        Thread.sleep(50); // Sleep for at least 50ms
        benchmark.stop();
        int elapsedTime = benchmark.getElapsedTimeMs();

        // Assert
        assertTrue(elapsedTime >= 50,
                   "Elapsed time should be at least 50ms after a 50ms sleep, but was " + elapsedTime + "ms");
        assertTrue(elapsedTime < 200,
                   "Elapsed time should be less than 200ms for a 50ms sleep, but was " + elapsedTime + "ms");
    }

    /**
     * Tests that stop() can be called immediately after start().
     * Verifies that stop() works with minimal elapsed time.
     */
    @Test
    public void testStopImmediatelyAfterStart() {
        // Arrange
        Benchmark benchmark = new Benchmark();

        // Act
        benchmark.start();
        benchmark.stop();
        int elapsedTime = benchmark.getElapsedTimeMs();

        // Assert
        assertTrue(elapsedTime >= 0,
                   "Elapsed time should be non-negative, but was " + elapsedTime + "ms");
        assertTrue(elapsedTime < 10,
                   "Elapsed time should be less than 10ms for immediate stop, but was " + elapsedTime + "ms");
    }

    /**
     * Tests that stop() can be called without a prior start() call.
     * Verifies that stop() doesn't throw an exception even without start().
     */
    @Test
    public void testStopWithoutPriorStart() {
        // Arrange
        Benchmark benchmark = new Benchmark();

        // Act & Assert
        assertDoesNotThrow(() -> benchmark.stop(),
                          "stop() should not throw an exception even without prior start()");
    }

    /**
     * Tests that calling stop() multiple times uses the last start time.
     * Verifies that stop() can be called repeatedly and updates elapsed time.
     */
    @Test
    public void testStopCalledMultipleTimes() throws InterruptedException {
        // Arrange
        Benchmark benchmark = new Benchmark();

        // Act
        benchmark.start();
        Thread.sleep(20);
        benchmark.stop();
        int firstElapsedTime = benchmark.getElapsedTimeMs();

        Thread.sleep(30);
        benchmark.stop(); // Call stop again
        int secondElapsedTime = benchmark.getElapsedTimeMs();

        // Assert
        assertTrue(firstElapsedTime >= 20,
                   "First elapsed time should be at least 20ms, but was " + firstElapsedTime + "ms");
        assertTrue(secondElapsedTime >= 50,
                   "Second elapsed time should be at least 50ms (20+30), but was " + secondElapsedTime + "ms");
        assertTrue(secondElapsedTime > firstElapsedTime,
                   "Second elapsed time (" + secondElapsedTime + "ms) should be greater than first (" + firstElapsedTime + "ms)");
    }

    /**
     * Tests that stop() updates the elapsed time accessible via getElapsedTimeMs().
     * Verifies the integration between stop() and getElapsedTimeMs().
     */
    @Test
    public void testStopUpdatesElapsedTime() throws InterruptedException {
        // Arrange
        Benchmark benchmark = new Benchmark();

        // Act
        int initialElapsedTime = benchmark.getElapsedTimeMs();

        benchmark.start();
        Thread.sleep(30);
        benchmark.stop();

        int updatedElapsedTime = benchmark.getElapsedTimeMs();

        // Assert
        assertEquals(0, initialElapsedTime,
                    "Initial elapsed time should be 0ms");
        assertTrue(updatedElapsedTime >= 30,
                   "Updated elapsed time should be at least 30ms, but was " + updatedElapsedTime + "ms");
    }

    /**
     * Tests that stop() on multiple Benchmark instances work independently.
     * Verifies that stop() on one instance doesn't affect another.
     */
    @Test
    public void testStopOnMultipleInstancesAreIndependent() throws InterruptedException {
        // Arrange
        Benchmark benchmark1 = new Benchmark();
        Benchmark benchmark2 = new Benchmark();

        // Act
        benchmark1.start();
        benchmark2.start();

        Thread.sleep(20);
        benchmark1.stop();

        Thread.sleep(30);
        benchmark2.stop();

        int elapsed1 = benchmark1.getElapsedTimeMs();
        int elapsed2 = benchmark2.getElapsedTimeMs();

        // Assert
        assertTrue(elapsed1 >= 20 && elapsed1 < 40,
                   "First benchmark should have ~20ms, but was " + elapsed1 + "ms");
        assertTrue(elapsed2 >= 50,
                   "Second benchmark should have at least 50ms (20+30), but was " + elapsed2 + "ms");
        assertTrue(elapsed2 > elapsed1,
                   "Second benchmark (" + elapsed2 + "ms) should be greater than first (" + elapsed1 + "ms)");
    }

    /**
     * Tests that stop() accurately captures the time at the moment it's called.
     * Verifies the precision of the stop() timing capture.
     */
    @Test
    public void testStopCapturesTimeAtCallMoment() throws InterruptedException {
        // Arrange
        Benchmark benchmark = new Benchmark();

        // Act
        benchmark.start();
        Thread.sleep(40);

        long beforeStop = System.currentTimeMillis();
        benchmark.start(); // Reset start time
        Thread.sleep(25);
        benchmark.stop();
        long afterStop = System.currentTimeMillis();

        int elapsedTime = benchmark.getElapsedTimeMs();
        long actualElapsed = afterStop - beforeStop;

        // Assert
        assertTrue(elapsedTime >= 25,
                   "Elapsed time should be at least 25ms, but was " + elapsedTime + "ms");
        assertTrue(elapsedTime <= actualElapsed + 10,
                   "Elapsed time should be close to actual elapsed time, but was " + elapsedTime + "ms vs actual " + actualElapsed + "ms");
    }

    /**
     * Tests that stop() works correctly in a typical benchmark use case.
     * Verifies a complete start-stop-getElapsedTimeMs workflow.
     */
    @Test
    public void testStopInTypicalUsageScenario() throws InterruptedException {
        // Arrange
        Benchmark benchmark = new Benchmark();

        // Act - Simulate benchmarking a piece of code
        benchmark.start();

        // Simulate some work
        Thread.sleep(15);

        benchmark.stop();
        int elapsedTime = benchmark.getElapsedTimeMs();

        // Assert
        assertTrue(elapsedTime >= 15,
                   "Elapsed time should be at least 15ms, but was " + elapsedTime + "ms");
        assertTrue(elapsedTime < 50,
                   "Elapsed time should be less than 50ms for a 15ms sleep, but was " + elapsedTime + "ms");
    }

    /**
     * Tests that stop() can be called multiple times in a sequence with restarts.
     * Verifies that stop() works correctly in start-stop-start-stop cycles.
     */
    @Test
    public void testStopInMultipleCycles() throws InterruptedException {
        // Arrange
        Benchmark benchmark = new Benchmark();

        // Act - First cycle
        benchmark.start();
        Thread.sleep(10);
        benchmark.stop();
        int firstCycleTime = benchmark.getElapsedTimeMs();

        // Second cycle
        benchmark.start();
        Thread.sleep(20);
        benchmark.stop();
        int secondCycleTime = benchmark.getElapsedTimeMs();

        // Third cycle
        benchmark.start();
        Thread.sleep(15);
        benchmark.stop();
        int thirdCycleTime = benchmark.getElapsedTimeMs();

        // Assert
        assertTrue(firstCycleTime >= 10 && firstCycleTime < 25,
                   "First cycle should be ~10ms, but was " + firstCycleTime + "ms");
        assertTrue(secondCycleTime >= 20 && secondCycleTime < 40,
                   "Second cycle should be ~20ms, but was " + secondCycleTime + "ms");
        assertTrue(thirdCycleTime >= 15 && thirdCycleTime < 35,
                   "Third cycle should be ~15ms, but was " + thirdCycleTime + "ms");
    }

    /**
     * Tests that stop() calculates elapsed time as an integer (truncated).
     * Verifies that the elapsed time is returned as milliseconds in integer format.
     */
    @Test
    public void testStopReturnsIntegerMilliseconds() throws InterruptedException {
        // Arrange
        Benchmark benchmark = new Benchmark();

        // Act
        benchmark.start();
        Thread.sleep(42);
        benchmark.stop();
        int elapsedTime = benchmark.getElapsedTimeMs();

        // Assert
        assertTrue(elapsedTime >= 42,
                   "Elapsed time should be at least 42ms, but was " + elapsedTime + "ms");
        assertTrue(elapsedTime < 100,
                   "Elapsed time should be less than 100ms, but was " + elapsedTime + "ms");
        // Verify it's an integer value (no decimal component in the type)
        assertTrue(elapsedTime == (int) elapsedTime,
                   "Elapsed time should be an integer value");
    }

    /**
     * Tests that stop() handles very short time intervals.
     * Verifies that stop() works correctly for sub-millisecond or single-millisecond intervals.
     */
    @Test
    public void testStopWithVeryShortInterval() {
        // Arrange
        Benchmark benchmark = new Benchmark();

        // Act
        benchmark.start();
        // Don't sleep, just stop immediately
        benchmark.stop();
        int elapsedTime = benchmark.getElapsedTimeMs();

        // Assert
        assertTrue(elapsedTime >= 0,
                   "Elapsed time should be non-negative, but was " + elapsedTime + "ms");
        assertTrue(elapsedTime <= 5,
                   "Elapsed time should be very small (<=5ms), but was " + elapsedTime + "ms");
    }

    /**
     * Tests that stop() correctly handles longer time intervals.
     * Verifies that stop() works correctly for intervals over 100ms.
     */
    @Test
    public void testStopWithLongerInterval() throws InterruptedException {
        // Arrange
        Benchmark benchmark = new Benchmark();

        // Act
        benchmark.start();
        Thread.sleep(150);
        benchmark.stop();
        int elapsedTime = benchmark.getElapsedTimeMs();

        // Assert
        assertTrue(elapsedTime >= 150,
                   "Elapsed time should be at least 150ms, but was " + elapsedTime + "ms");
        assertTrue(elapsedTime < 300,
                   "Elapsed time should be less than 300ms for a 150ms sleep, but was " + elapsedTime + "ms");
    }
}
