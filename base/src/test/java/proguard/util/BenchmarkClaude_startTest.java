package proguard.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for {@link Benchmark#start()} method.
 * Tests the start() method's behavior and timing capture functionality.
 */
public class BenchmarkClaude_startTest {

    /**
     * Tests that start() executes without throwing an exception.
     * Verifies the basic functionality of the start() method.
     */
    @Test
    public void testStartExecutesSuccessfully() {
        // Arrange
        Benchmark benchmark = new Benchmark();

        // Act & Assert
        assertDoesNotThrow(() -> benchmark.start(),
                          "start() should execute without throwing an exception");
    }

    /**
     * Tests that start() can be called immediately after construction.
     * Verifies that start() works on a freshly created Benchmark instance.
     */
    @Test
    public void testStartAfterConstruction() {
        // Arrange
        Benchmark benchmark = new Benchmark();

        // Act & Assert
        assertDoesNotThrow(() -> benchmark.start(),
                          "start() should work immediately after construction");
    }

    /**
     * Tests that start() followed by stop() produces a valid elapsed time.
     * Verifies that start() properly captures the starting time.
     */
    @Test
    public void testStartFollowedByStopProducesValidElapsedTime() throws InterruptedException {
        // Arrange
        Benchmark benchmark = new Benchmark();

        // Act
        benchmark.start();
        Thread.sleep(10); // Sleep for at least 10ms
        benchmark.stop();
        int elapsedTime = benchmark.getElapsedTimeMs();

        // Assert
        assertTrue(elapsedTime >= 10,
                   "Elapsed time should be at least 10ms after a 10ms sleep, but was " + elapsedTime + "ms");
        assertTrue(elapsedTime < 1000,
                   "Elapsed time should be less than 1000ms for a 10ms sleep, but was " + elapsedTime + "ms");
    }

    /**
     * Tests that start() can be called multiple times on the same instance.
     * Verifies that subsequent calls to start() reset the timing.
     */
    @Test
    public void testStartCanBeCalledMultipleTimes() throws InterruptedException {
        // Arrange
        Benchmark benchmark = new Benchmark();

        // Act
        benchmark.start();
        Thread.sleep(20);
        benchmark.stop();
        int firstElapsedTime = benchmark.getElapsedTimeMs();

        // Start again (resetting the timer)
        benchmark.start();
        Thread.sleep(10);
        benchmark.stop();
        int secondElapsedTime = benchmark.getElapsedTimeMs();

        // Assert
        assertTrue(firstElapsedTime >= 20,
                   "First elapsed time should be at least 20ms, but was " + firstElapsedTime + "ms");
        assertTrue(secondElapsedTime >= 10,
                   "Second elapsed time should be at least 10ms, but was " + secondElapsedTime + "ms");
        assertTrue(secondElapsedTime < firstElapsedTime,
                   "Second elapsed time (" + secondElapsedTime + "ms) should be less than first (" + firstElapsedTime + "ms)");
    }

    /**
     * Tests that start() captures time close to when it's called.
     * Verifies the accuracy of the timing capture by start().
     */
    @Test
    public void testStartCapturesCurrentTime() throws InterruptedException {
        // Arrange
        Benchmark benchmark = new Benchmark();

        // Act
        long beforeStart = System.currentTimeMillis();
        benchmark.start();
        long afterStart = System.currentTimeMillis();

        Thread.sleep(50); // Sufficient time to measure
        benchmark.stop();
        int elapsedTime = benchmark.getElapsedTimeMs();

        // The elapsed time should be close to 50ms, accounting for when start() was called
        // The timing should reflect that start() was called between beforeStart and afterStart
        long expectedMinTime = 50 - (afterStart - beforeStart);

        // Assert
        assertTrue(elapsedTime >= expectedMinTime,
                   "Elapsed time should be at least " + expectedMinTime + "ms, but was " + elapsedTime + "ms");
        assertTrue(elapsedTime <= 100,
                   "Elapsed time should be less than 100ms for a 50ms sleep, but was " + elapsedTime + "ms");
    }

    /**
     * Tests that multiple Benchmark instances can call start() independently.
     * Verifies that start() on one instance doesn't affect another.
     */
    @Test
    public void testStartOnMultipleInstancesAreIndependent() throws InterruptedException {
        // Arrange
        Benchmark benchmark1 = new Benchmark();
        Benchmark benchmark2 = new Benchmark();

        // Act
        benchmark1.start();
        Thread.sleep(20);

        benchmark2.start();
        Thread.sleep(10);

        benchmark1.stop();
        benchmark2.stop();

        int elapsed1 = benchmark1.getElapsedTimeMs();
        int elapsed2 = benchmark2.getElapsedTimeMs();

        // Assert
        assertTrue(elapsed1 >= 30,
                   "First benchmark should have at least 30ms (20+10), but was " + elapsed1 + "ms");
        assertTrue(elapsed2 >= 10 && elapsed2 < 25,
                   "Second benchmark should have at least 10ms but less than 25ms, but was " + elapsed2 + "ms");
        assertTrue(elapsed1 > elapsed2,
                   "First benchmark (" + elapsed1 + "ms) should be greater than second (" + elapsed2 + "ms)");
    }

    /**
     * Tests that calling start() resets the previous timing.
     * Verifies that a new call to start() doesn't accumulate previous times.
     */
    @Test
    public void testStartResetsTimer() throws InterruptedException {
        // Arrange
        Benchmark benchmark = new Benchmark();

        // Act - First timing cycle
        benchmark.start();
        Thread.sleep(50);
        benchmark.stop();

        // Start again immediately (should reset, not accumulate)
        benchmark.start();
        Thread.sleep(10);
        benchmark.stop();
        int elapsedTime = benchmark.getElapsedTimeMs();

        // Assert - elapsed time should reflect only the second cycle (~10ms), not 60ms
        assertTrue(elapsedTime >= 10,
                   "Elapsed time should be at least 10ms, but was " + elapsedTime + "ms");
        assertTrue(elapsedTime < 30,
                   "Elapsed time should be less than 30ms (not accumulated), but was " + elapsedTime + "ms");
    }

    /**
     * Tests that start() followed immediately by stop() produces near-zero elapsed time.
     * Verifies that start() captures the time accurately without delay.
     */
    @Test
    public void testStartFollowedImmediatelyByStop() {
        // Arrange
        Benchmark benchmark = new Benchmark();

        // Act
        benchmark.start();
        benchmark.stop(); // Stop immediately
        int elapsedTime = benchmark.getElapsedTimeMs();

        // Assert - should be very close to 0, but allow for minimal system time variance
        assertTrue(elapsedTime >= 0,
                   "Elapsed time should be non-negative, but was " + elapsedTime + "ms");
        assertTrue(elapsedTime < 10,
                   "Elapsed time should be less than 10ms for immediate stop, but was " + elapsedTime + "ms");
    }

    /**
     * Tests that start() can be called without subsequent stop() call.
     * Verifies that start() doesn't fail if stop() is never called.
     */
    @Test
    public void testStartWithoutStop() {
        // Arrange
        Benchmark benchmark = new Benchmark();

        // Act & Assert
        assertDoesNotThrow(() -> benchmark.start(),
                          "start() should work without subsequent stop() call");

        // The benchmark object should still be usable
        assertDoesNotThrow(() -> benchmark.getElapsedTimeMs(),
                          "getElapsedTimeMs() should work even if stop() hasn't been called");
    }

    /**
     * Tests that calling start() twice without an intervening stop().
     * Verifies that start() can be called multiple times in succession.
     */
    @Test
    public void testStartCalledConsecutively() throws InterruptedException {
        // Arrange
        Benchmark benchmark = new Benchmark();

        // Act
        benchmark.start();
        Thread.sleep(20);
        benchmark.start(); // Call start again without stop
        Thread.sleep(10);
        benchmark.stop();
        int elapsedTime = benchmark.getElapsedTimeMs();

        // Assert - elapsed time should be ~10ms from the second start, not 30ms
        assertTrue(elapsedTime >= 10,
                   "Elapsed time should be at least 10ms, but was " + elapsedTime + "ms");
        assertTrue(elapsedTime < 25,
                   "Elapsed time should reflect time from second start only (<25ms), but was " + elapsedTime + "ms");
    }
}
