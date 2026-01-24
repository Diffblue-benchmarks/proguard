package proguard.util.kotlin;

import org.junit.jupiter.api.Test;
import proguard.AppView;
import proguard.classfile.ClassPool;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for {@link KotlinUnsupportedVersionChecker}.
 * Tests all methods to ensure proper functionality of KotlinUnsupportedVersionChecker.
 */
public class KotlinUnsupportedVersionCheckerClaudeTest {

    // ========== Constructor Tests ==========

    /**
     * Tests the no-argument constructor.
     * Verifies that the KotlinUnsupportedVersionChecker can be instantiated.
     */
    @Test
    public void testConstructor() {
        // Act
        KotlinUnsupportedVersionChecker checker = new KotlinUnsupportedVersionChecker();

        // Assert
        assertNotNull(checker, "KotlinUnsupportedVersionChecker should be instantiated");
    }

    /**
     * Tests that the KotlinUnsupportedVersionChecker implements the Pass interface.
     */
    @Test
    public void testImplementsPassInterface() {
        // Arrange
        KotlinUnsupportedVersionChecker checker = new KotlinUnsupportedVersionChecker();

        // Assert
        assertTrue(checker instanceof proguard.pass.Pass,
                   "KotlinUnsupportedVersionChecker should implement Pass interface");
    }

    /**
     * Tests that multiple instances can be created independently.
     */
    @Test
    public void testMultipleInstancesCreation() {
        // Act
        KotlinUnsupportedVersionChecker checker1 = new KotlinUnsupportedVersionChecker();
        KotlinUnsupportedVersionChecker checker2 = new KotlinUnsupportedVersionChecker();
        KotlinUnsupportedVersionChecker checker3 = new KotlinUnsupportedVersionChecker();

        // Assert
        assertNotNull(checker1, "First checker should be instantiated");
        assertNotNull(checker2, "Second checker should be instantiated");
        assertNotNull(checker3, "Third checker should be instantiated");
        assertNotSame(checker1, checker2, "Checkers should be different instances");
        assertNotSame(checker2, checker3, "Checkers should be different instances");
        assertNotSame(checker1, checker3, "Checkers should be different instances");
    }

    // ========== execute() Tests ==========

    /**
     * Tests execute() with an empty AppView.
     * Verifies that execution completes without errors when there are no classes.
     */
    @Test
    public void testExecuteWithEmptyAppView() throws Exception {
        // Arrange
        KotlinUnsupportedVersionChecker checker = new KotlinUnsupportedVersionChecker();
        AppView appView = new AppView();

        // Act & Assert - Should not throw any exception
        assertDoesNotThrow(() -> checker.execute(appView));
    }

    /**
     * Tests execute() with an AppView containing empty class pools.
     * Verifies that execution completes without errors.
     */
    @Test
    public void testExecuteWithEmptyClassPools() throws Exception {
        // Arrange
        KotlinUnsupportedVersionChecker checker = new KotlinUnsupportedVersionChecker();
        ClassPool programClassPool = new ClassPool();
        ClassPool libraryClassPool = new ClassPool();
        AppView appView = new AppView(programClassPool, libraryClassPool);

        // Act & Assert - Should not throw any exception
        assertDoesNotThrow(() -> checker.execute(appView));
    }

    /**
     * Tests execute() with an AppView to ensure it processes successfully.
     * Verifies that the method completes without throwing exceptions.
     */
    @Test
    public void testExecuteDoesNotThrowException() throws Exception {
        // Arrange
        KotlinUnsupportedVersionChecker checker = new KotlinUnsupportedVersionChecker();
        AppView appView = new AppView(new ClassPool(), new ClassPool());

        // Act
        checker.execute(appView);

        // Assert - If we reach here, no exception was thrown
        assertTrue(true, "execute() should complete without throwing an exception");
    }

    /**
     * Tests execute() can be called multiple times on the same checker instance.
     * Verifies that the checker is reusable.
     */
    @Test
    public void testExecuteMultipleTimes() throws Exception {
        // Arrange
        KotlinUnsupportedVersionChecker checker = new KotlinUnsupportedVersionChecker();
        AppView appView1 = new AppView();
        AppView appView2 = new AppView();

        // Act & Assert - Should not throw any exception on multiple calls
        assertDoesNotThrow(() -> {
            checker.execute(appView1);
            checker.execute(appView2);
        });
    }

    /**
     * Tests execute() with the same AppView multiple times.
     * Verifies that the checker can process the same view multiple times.
     */
    @Test
    public void testExecuteSameAppViewMultipleTimes() throws Exception {
        // Arrange
        KotlinUnsupportedVersionChecker checker = new KotlinUnsupportedVersionChecker();
        AppView appView = new AppView();

        // Act & Assert - Should not throw any exception
        assertDoesNotThrow(() -> {
            checker.execute(appView);
            checker.execute(appView);
            checker.execute(appView);
        });
    }

    /**
     * Tests execute() with different checker instances on the same AppView.
     * Verifies that multiple checker instances can process the same view.
     */
    @Test
    public void testExecuteWithMultipleCheckerInstances() throws Exception {
        // Arrange
        KotlinUnsupportedVersionChecker checker1 = new KotlinUnsupportedVersionChecker();
        KotlinUnsupportedVersionChecker checker2 = new KotlinUnsupportedVersionChecker();
        AppView appView = new AppView();

        // Act & Assert - Should not throw any exception
        assertDoesNotThrow(() -> {
            checker1.execute(appView);
            checker2.execute(appView);
        });
    }

    /**
     * Tests that execute() doesn't modify the AppView structure.
     * Verifies that the class pools remain non-null after execution.
     */
    @Test
    public void testExecuteDoesNotModifyAppViewStructure() throws Exception {
        // Arrange
        KotlinUnsupportedVersionChecker checker = new KotlinUnsupportedVersionChecker();
        ClassPool programClassPool = new ClassPool();
        ClassPool libraryClassPool = new ClassPool();
        AppView appView = new AppView(programClassPool, libraryClassPool);

        // Act
        checker.execute(appView);

        // Assert - AppView structure should remain intact
        assertNotNull(appView.programClassPool, "Program class pool should not be null");
        assertNotNull(appView.libraryClassPool, "Library class pool should not be null");
        assertSame(programClassPool, appView.programClassPool,
                   "Program class pool should be the same instance");
        assertSame(libraryClassPool, appView.libraryClassPool,
                   "Library class pool should be the same instance");
    }

    /**
     * Tests execute() with null program class pool.
     * Verifies the behavior when program class pool is not initialized.
     */
    @Test
    public void testExecuteWithNullProgramClassPool() {
        // Arrange
        KotlinUnsupportedVersionChecker checker = new KotlinUnsupportedVersionChecker();
        AppView appView = new AppView(null, new ClassPool());

        // Act & Assert - Should handle null class pool gracefully or throw NPE
        assertThrows(NullPointerException.class, () -> checker.execute(appView),
                     "execute() should throw NullPointerException for null program class pool");
    }

    /**
     * Tests execute() with null library class pool.
     * Verifies the behavior when library class pool is not initialized.
     */
    @Test
    public void testExecuteWithNullLibraryClassPool() {
        // Arrange
        KotlinUnsupportedVersionChecker checker = new KotlinUnsupportedVersionChecker();
        AppView appView = new AppView(new ClassPool(), null);

        // Act & Assert - Should handle null class pool gracefully or throw NPE
        assertThrows(NullPointerException.class, () -> checker.execute(appView),
                     "execute() should throw NullPointerException for null library class pool");
    }

    /**
     * Tests execute() with both class pools null.
     * Verifies the behavior when both class pools are not initialized.
     */
    @Test
    public void testExecuteWithBothClassPoolsNull() {
        // Arrange
        KotlinUnsupportedVersionChecker checker = new KotlinUnsupportedVersionChecker();
        AppView appView = new AppView(null, null);

        // Act & Assert - Should handle null class pools gracefully or throw NPE
        assertThrows(NullPointerException.class, () -> checker.execute(appView),
                     "execute() should throw NullPointerException for null class pools");
    }

    // ========== Integration Tests ==========

    /**
     * Integration test: Create checker, execute, and verify no exceptions.
     */
    @Test
    public void testCompleteWorkflow() throws Exception {
        // Arrange
        KotlinUnsupportedVersionChecker checker = new KotlinUnsupportedVersionChecker();
        ClassPool programClassPool = new ClassPool();
        ClassPool libraryClassPool = new ClassPool();
        AppView appView = new AppView(programClassPool, libraryClassPool);

        // Act
        checker.execute(appView);

        // Assert - Verify the process completed successfully
        assertNotNull(appView.programClassPool);
        assertNotNull(appView.libraryClassPool);
    }

    /**
     * Integration test: Verify multiple checkers can be created and used independently.
     */
    @Test
    public void testMultipleCheckersIndependence() throws Exception {
        // Arrange
        KotlinUnsupportedVersionChecker checker1 = new KotlinUnsupportedVersionChecker();
        KotlinUnsupportedVersionChecker checker2 = new KotlinUnsupportedVersionChecker();
        KotlinUnsupportedVersionChecker checker3 = new KotlinUnsupportedVersionChecker();
        AppView appView = new AppView();

        // Act & Assert - All checkers should work independently
        assertDoesNotThrow(() -> {
            checker1.execute(appView);
            checker2.execute(appView);
            checker3.execute(appView);
        });
    }

    /**
     * Tests that execute() is idempotent when called on an empty AppView.
     * Multiple executions should not change the outcome.
     */
    @Test
    public void testExecuteIdempotency() throws Exception {
        // Arrange
        KotlinUnsupportedVersionChecker checker = new KotlinUnsupportedVersionChecker();
        AppView appView = new AppView();

        // Act
        checker.execute(appView);
        checker.execute(appView);
        checker.execute(appView);

        // Assert - Should still have valid class pools
        assertNotNull(appView.programClassPool);
        assertNotNull(appView.libraryClassPool);
    }

    /**
     * Tests that getName() returns the expected fully qualified class name.
     */
    @Test
    public void testGetName() {
        // Arrange
        KotlinUnsupportedVersionChecker checker = new KotlinUnsupportedVersionChecker();

        // Act
        String name = checker.getName();

        // Assert
        assertEquals("proguard.util.kotlin.KotlinUnsupportedVersionChecker", name,
                     "getName() should return the fully qualified class name");
    }

    /**
     * Tests that getName() is consistent across multiple calls.
     */
    @Test
    public void testGetNameConsistency() {
        // Arrange
        KotlinUnsupportedVersionChecker checker = new KotlinUnsupportedVersionChecker();

        // Act
        String name1 = checker.getName();
        String name2 = checker.getName();
        String name3 = checker.getName();

        // Assert
        assertEquals(name1, name2, "getName() should return consistent value");
        assertEquals(name2, name3, "getName() should return consistent value");
    }

    /**
     * Tests behavior with freshly created class pools.
     * Ensures the checker works with newly instantiated pools.
     */
    @Test
    public void testExecuteWithFreshClassPools() throws Exception {
        // Arrange
        KotlinUnsupportedVersionChecker checker = new KotlinUnsupportedVersionChecker();
        AppView appView = new AppView(new ClassPool(), new ClassPool());

        // Act & Assert
        assertDoesNotThrow(() -> checker.execute(appView),
                          "Should execute without exception on fresh class pools");
    }

    /**
     * Tests that the checker can handle sequential processing of multiple AppViews.
     */
    @Test
    public void testSequentialProcessingOfMultipleAppViews() throws Exception {
        // Arrange
        KotlinUnsupportedVersionChecker checker = new KotlinUnsupportedVersionChecker();
        AppView appView1 = new AppView();
        AppView appView2 = new AppView();
        AppView appView3 = new AppView();

        // Act & Assert
        assertDoesNotThrow(() -> {
            checker.execute(appView1);
            checker.execute(appView2);
            checker.execute(appView3);
        }, "Should handle sequential processing of multiple AppViews");
    }

    /**
     * Tests that multiple checkers can process different AppViews in parallel pattern.
     */
    @Test
    public void testMultipleCheckersWithDifferentAppViews() throws Exception {
        // Arrange
        KotlinUnsupportedVersionChecker checker1 = new KotlinUnsupportedVersionChecker();
        KotlinUnsupportedVersionChecker checker2 = new KotlinUnsupportedVersionChecker();
        AppView appView1 = new AppView();
        AppView appView2 = new AppView();

        // Act & Assert
        assertDoesNotThrow(() -> {
            checker1.execute(appView1);
            checker2.execute(appView2);
        }, "Multiple checkers should process different AppViews independently");
    }

    /**
     * Tests that the checker maintains state across invocations.
     * Verifies the checker instance itself remains valid.
     */
    @Test
    public void testCheckerStateConsistency() throws Exception {
        // Arrange
        KotlinUnsupportedVersionChecker checker = new KotlinUnsupportedVersionChecker();
        AppView appView = new AppView();

        // Act
        checker.execute(appView);
        String nameAfterExecution = checker.getName();
        checker.execute(appView);
        String nameAfterSecondExecution = checker.getName();

        // Assert
        assertNotNull(checker, "Checker should remain valid after execution");
        assertEquals("proguard.util.kotlin.KotlinUnsupportedVersionChecker", nameAfterExecution);
        assertEquals(nameAfterExecution, nameAfterSecondExecution,
                     "Checker name should remain consistent");
    }
}
