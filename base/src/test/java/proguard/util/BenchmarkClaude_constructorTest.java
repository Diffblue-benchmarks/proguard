package proguard.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for {@link Benchmark#Benchmark()} constructor.
 * Tests the default constructor's behavior and initial state.
 */
public class BenchmarkClaude_constructorTest {

    /**
     * Tests that the constructor successfully creates a Benchmark instance.
     * Verifies that the object is not null and is properly initialized.
     */
    @Test
    public void testConstructorCreatesInstance() {
        // Act
        Benchmark benchmark = new Benchmark();

        // Assert
        assertNotNull(benchmark, "Constructor should create a non-null Benchmark instance");
    }

    /**
     * Tests that a newly constructed Benchmark has initial elapsed time of 0.
     * Verifies that the elapsedTimeMs field is initialized to 0.
     */
    @Test
    public void testConstructorInitializesElapsedTimeToZero() {
        // Act
        Benchmark benchmark = new Benchmark();

        // Assert
        assertEquals(0, benchmark.getElapsedTimeMs(),
                     "Newly constructed Benchmark should have elapsed time of 0ms");
    }

    /**
     * Tests that a newly constructed Benchmark is ready for immediate use.
     * Verifies that start() and stop() can be called on a freshly constructed instance.
     */
    @Test
    public void testConstructorCreatesUsableBenchmark() {
        // Act
        Benchmark benchmark = new Benchmark();

        // Assert - should be able to start and stop without exceptions
        assertDoesNotThrow(() -> {
            benchmark.start();
            benchmark.stop();
        }, "Newly constructed Benchmark should be immediately usable");
    }

    /**
     * Tests that multiple Benchmark instances can be created independently.
     * Verifies that each constructor call creates a separate instance.
     */
    @Test
    public void testConstructorCreatesIndependentInstances() {
        // Act
        Benchmark benchmark1 = new Benchmark();
        Benchmark benchmark2 = new Benchmark();

        // Assert
        assertNotSame(benchmark1, benchmark2,
                      "Each constructor call should create a separate instance");
    }

    /**
     * Tests that a newly constructed Benchmark can measure time correctly.
     * Verifies the complete workflow: construct, start, sleep, stop, get elapsed time.
     */
    @Test
    public void testConstructorWithSubsequentTimeMeasurement() throws InterruptedException {
        // Arrange
        Benchmark benchmark = new Benchmark();

        // Act
        benchmark.start();
        Thread.sleep(10); // Sleep for at least 10ms
        benchmark.stop();
        int elapsedTime = benchmark.getElapsedTimeMs();

        // Assert
        assertTrue(elapsedTime >= 10,
                   "Elapsed time should be at least 10ms, but was " + elapsedTime + "ms");
        assertTrue(elapsedTime < 1000,
                   "Elapsed time should be less than 1000ms for a 10ms sleep, but was " + elapsedTime + "ms");
    }

    /**
     * Tests that multiple Benchmark instances can run independently.
     * Verifies that creating and using multiple benchmarks doesn't cause interference.
     */
    @Test
    public void testMultipleConstructedBenchmarksRunIndependently() throws InterruptedException {
        // Arrange & Act
        Benchmark benchmark1 = new Benchmark();
        Benchmark benchmark2 = new Benchmark();

        benchmark1.start();
        Thread.sleep(20);
        benchmark1.stop();

        benchmark2.start();
        Thread.sleep(10);
        benchmark2.stop();

        // Assert
        int elapsed1 = benchmark1.getElapsedTimeMs();
        int elapsed2 = benchmark2.getElapsedTimeMs();

        assertTrue(elapsed1 >= 20,
                   "First benchmark should have at least 20ms, but was " + elapsed1 + "ms");
        assertTrue(elapsed2 >= 10 && elapsed2 < elapsed1,
                   "Second benchmark should have at least 10ms and less than first, but was " + elapsed2 + "ms");
    }

    /**
     * Tests that calling getElapsedTimeMs() immediately after construction returns 0.
     * Verifies the initial state without calling start() or stop().
     */
    @Test
    public void testGetElapsedTimeMsReturnsZeroAfterConstruction() {
        // Act
        Benchmark benchmark = new Benchmark();
        int elapsedTime = benchmark.getElapsedTimeMs();

        // Assert
        assertEquals(0, elapsedTime,
                     "getElapsedTimeMs() should return 0 immediately after construction");
    }

    /**
     * Tests that stop() can be called immediately after construction without start().
     * Verifies that the object handles this edge case gracefully.
     */
    @Test
    public void testStopWithoutStartAfterConstruction() {
        // Arrange
        Benchmark benchmark = new Benchmark();

        // Act & Assert - should not throw an exception
        assertDoesNotThrow(() -> benchmark.stop(),
                          "Calling stop() without start() should not throw an exception");
    }
}
