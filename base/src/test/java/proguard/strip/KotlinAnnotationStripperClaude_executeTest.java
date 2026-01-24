package proguard.strip;

import org.junit.jupiter.api.Test;
import proguard.AppView;
import proguard.Configuration;
import proguard.classfile.ClassPool;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for {@link KotlinAnnotationStripper#execute(AppView)} method.
 * Tests the execution of KotlinAnnotationStripper with various configurations and AppView states.
 */
public class KotlinAnnotationStripperClaude_executeTest {

    /**
     * Tests execute() with a minimal valid AppView and Configuration.
     * Verifies that the method can complete successfully with empty class pools.
     */
    @Test
    public void testExecuteWithMinimalValidAppView() {
        // Arrange - Create minimal configuration and AppView
        Configuration configuration = new Configuration();
        AppView appView = new AppView();
        KotlinAnnotationStripper stripper = new KotlinAnnotationStripper(configuration);

        // Act & Assert - Execute should complete without throwing exceptions
        assertDoesNotThrow(() -> stripper.execute(appView),
            "execute() should complete successfully with minimal AppView");
    }

    /**
     * Tests execute() with null AppView parameter.
     * Verifies that a NullPointerException is thrown.
     */
    @Test
    public void testExecuteWithNullAppView() {
        // Arrange
        Configuration configuration = new Configuration();
        KotlinAnnotationStripper stripper = new KotlinAnnotationStripper(configuration);

        // Act & Assert - Should throw NullPointerException
        assertThrows(NullPointerException.class, () -> {
            stripper.execute(null);
        }, "execute() should throw NullPointerException for null AppView");
    }

    /**
     * Tests execute() with empty program class pool.
     * Verifies that the method handles empty class pools correctly.
     */
    @Test
    public void testExecuteWithEmptyProgramClassPool() {
        // Arrange
        Configuration configuration = new Configuration();
        ClassPool emptyProgramClassPool = new ClassPool();
        ClassPool libraryClassPool = new ClassPool();
        AppView appView = new AppView(emptyProgramClassPool, libraryClassPool);
        KotlinAnnotationStripper stripper = new KotlinAnnotationStripper(configuration);

        // Act & Assert
        assertDoesNotThrow(() -> stripper.execute(appView),
            "execute() should handle empty program class pool");
    }

    /**
     * Tests execute() with empty library class pool.
     * Verifies that the method handles empty library class pools correctly.
     */
    @Test
    public void testExecuteWithEmptyLibraryClassPool() {
        // Arrange
        Configuration configuration = new Configuration();
        ClassPool programClassPool = new ClassPool();
        ClassPool emptyLibraryClassPool = new ClassPool();
        AppView appView = new AppView(programClassPool, emptyLibraryClassPool);
        KotlinAnnotationStripper stripper = new KotlinAnnotationStripper(configuration);

        // Act & Assert
        assertDoesNotThrow(() -> stripper.execute(appView),
            "execute() should handle empty library class pool");
    }

    /**
     * Tests execute() with both empty program and library class pools.
     * Verifies the complete empty state is handled gracefully.
     */
    @Test
    public void testExecuteWithBothEmptyClassPools() {
        // Arrange
        Configuration configuration = new Configuration();
        ClassPool emptyProgramClassPool = new ClassPool();
        ClassPool emptyLibraryClassPool = new ClassPool();
        AppView appView = new AppView(emptyProgramClassPool, emptyLibraryClassPool);
        KotlinAnnotationStripper stripper = new KotlinAnnotationStripper(configuration);

        // Act & Assert
        assertDoesNotThrow(() -> stripper.execute(appView),
            "execute() should handle both empty class pools");
    }

    /**
     * Tests execute() is called twice on the same stripper.
     * Verifies that multiple executions are supported.
     */
    @Test
    public void testExecuteCalledMultipleTimes() {
        // Arrange
        Configuration configuration = new Configuration();
        AppView appView = new AppView();
        KotlinAnnotationStripper stripper = new KotlinAnnotationStripper(configuration);

        // Act - Execute twice
        stripper.execute(appView);

        // Assert - Second execution should also complete successfully
        assertDoesNotThrow(() -> stripper.execute(appView),
            "execute() should support being called multiple times");
    }

    /**
     * Tests execute() with different AppView instances.
     * Verifies that the same stripper can process different AppViews.
     */
    @Test
    public void testExecuteWithDifferentAppViews() {
        // Arrange
        Configuration configuration = new Configuration();
        AppView appView1 = new AppView();
        AppView appView2 = new AppView();
        KotlinAnnotationStripper stripper = new KotlinAnnotationStripper(configuration);

        // Act & Assert - Execute with first AppView
        assertDoesNotThrow(() -> stripper.execute(appView1),
            "execute() should work with first AppView");

        // Act & Assert - Execute with second AppView
        assertDoesNotThrow(() -> stripper.execute(appView2),
            "execute() should work with second AppView");
    }

    /**
     * Tests execute() with configuration containing various settings.
     * Verifies that different configuration options don't affect execution.
     */
    @Test
    public void testExecuteWithVariousConfigurationSettings() {
        // Arrange
        Configuration configuration = new Configuration();
        configuration.verbose = true;
        configuration.obfuscate = true;
        configuration.shrink = true;
        configuration.optimize = true;

        AppView appView = new AppView();
        KotlinAnnotationStripper stripper = new KotlinAnnotationStripper(configuration);

        // Act & Assert
        assertDoesNotThrow(() -> stripper.execute(appView),
            "execute() should handle configuration with various settings");
    }

    /**
     * Tests execute() with null configuration.
     * Verifies that null configuration is handled (though the constructor stores it).
     */
    @Test
    public void testExecuteWithNullConfiguration() {
        // Arrange
        KotlinAnnotationStripper stripper = new KotlinAnnotationStripper(null);
        AppView appView = new AppView();

        // Act & Assert - Should complete successfully as configuration is not used in execute
        assertDoesNotThrow(() -> stripper.execute(appView),
            "execute() should handle null configuration");
    }

    /**
     * Tests execute() with AppView created using default constructor.
     * Verifies that default AppView initialization works correctly.
     */
    @Test
    public void testExecuteWithDefaultAppView() {
        // Arrange
        Configuration configuration = new Configuration();
        AppView appView = new AppView(); // Default constructor
        KotlinAnnotationStripper stripper = new KotlinAnnotationStripper(configuration);

        // Act & Assert
        assertDoesNotThrow(() -> stripper.execute(appView),
            "execute() should work with default AppView constructor");
    }

    /**
     * Tests execute() with AppView created using two-parameter constructor.
     * Verifies that AppView with explicit class pools works correctly.
     */
    @Test
    public void testExecuteWithTwoParameterAppView() {
        // Arrange
        Configuration configuration = new Configuration();
        ClassPool programClassPool = new ClassPool();
        ClassPool libraryClassPool = new ClassPool();
        AppView appView = new AppView(programClassPool, libraryClassPool);
        KotlinAnnotationStripper stripper = new KotlinAnnotationStripper(configuration);

        // Act & Assert
        assertDoesNotThrow(() -> stripper.execute(appView),
            "execute() should work with two-parameter AppView constructor");
    }

    /**
     * Tests execute() with verbose configuration enabled.
     * Verifies that verbose logging doesn't affect execution.
     */
    @Test
    public void testExecuteWithVerboseEnabled() {
        // Arrange
        Configuration configuration = new Configuration();
        configuration.verbose = true;

        AppView appView = new AppView();
        KotlinAnnotationStripper stripper = new KotlinAnnotationStripper(configuration);

        // Act & Assert
        assertDoesNotThrow(() -> stripper.execute(appView),
            "execute() should handle verbose configuration");
    }

    /**
     * Tests execute() with optimize enabled in configuration.
     * Verifies that optimization settings don't affect the stripper execution.
     */
    @Test
    public void testExecuteWithOptimizeEnabled() {
        // Arrange
        Configuration configuration = new Configuration();
        configuration.optimize = true;

        AppView appView = new AppView();
        KotlinAnnotationStripper stripper = new KotlinAnnotationStripper(configuration);

        // Act & Assert
        assertDoesNotThrow(() -> stripper.execute(appView),
            "execute() should handle optimize configuration");
    }

    /**
     * Tests execute() with shrink enabled in configuration.
     * Verifies that shrink settings don't affect the stripper execution.
     */
    @Test
    public void testExecuteWithShrinkEnabled() {
        // Arrange
        Configuration configuration = new Configuration();
        configuration.shrink = true;

        AppView appView = new AppView();
        KotlinAnnotationStripper stripper = new KotlinAnnotationStripper(configuration);

        // Act & Assert
        assertDoesNotThrow(() -> stripper.execute(appView),
            "execute() should handle shrink configuration");
    }

    /**
     * Tests execute() with obfuscate enabled in configuration.
     * Verifies that obfuscation settings don't affect the stripper execution.
     */
    @Test
    public void testExecuteWithObfuscateEnabled() {
        // Arrange
        Configuration configuration = new Configuration();
        configuration.obfuscate = true;

        AppView appView = new AppView();
        KotlinAnnotationStripper stripper = new KotlinAnnotationStripper(configuration);

        // Act & Assert
        assertDoesNotThrow(() -> stripper.execute(appView),
            "execute() should handle obfuscate configuration");
    }

    /**
     * Tests execute() with all processing options enabled.
     * Verifies that the method handles full configuration.
     */
    @Test
    public void testExecuteWithAllProcessingEnabled() {
        // Arrange
        Configuration configuration = new Configuration();
        configuration.shrink = true;
        configuration.optimize = true;
        configuration.obfuscate = true;
        configuration.verbose = true;

        AppView appView = new AppView();
        KotlinAnnotationStripper stripper = new KotlinAnnotationStripper(configuration);

        // Act & Assert
        assertDoesNotThrow(() -> stripper.execute(appView),
            "execute() should handle all processing options enabled");
    }

    /**
     * Tests execute() with keepKotlinMetadata enabled.
     * Verifies that Kotlin metadata configuration doesn't cause issues.
     */
    @Test
    public void testExecuteWithKeepKotlinMetadata() {
        // Arrange
        Configuration configuration = new Configuration();
        configuration.keepKotlinMetadata = true;

        AppView appView = new AppView();
        KotlinAnnotationStripper stripper = new KotlinAnnotationStripper(configuration);

        // Act & Assert
        assertDoesNotThrow(() -> stripper.execute(appView),
            "execute() should handle keepKotlinMetadata configuration");
    }

    /**
     * Tests execute() with multiple strippers on the same AppView.
     * Verifies that multiple strippers can process the same AppView independently.
     */
    @Test
    public void testExecuteWithMultipleStrippersOnSameAppView() {
        // Arrange
        Configuration configuration1 = new Configuration();
        Configuration configuration2 = new Configuration();
        AppView appView = new AppView();

        KotlinAnnotationStripper stripper1 = new KotlinAnnotationStripper(configuration1);
        KotlinAnnotationStripper stripper2 = new KotlinAnnotationStripper(configuration2);

        // Act & Assert
        assertDoesNotThrow(() -> stripper1.execute(appView),
            "First stripper should execute successfully");
        assertDoesNotThrow(() -> stripper2.execute(appView),
            "Second stripper should execute successfully");
    }

    /**
     * Tests execute() with preverify enabled.
     * Verifies that preverification configuration doesn't affect execution.
     */
    @Test
    public void testExecuteWithPreverifyEnabled() {
        // Arrange
        Configuration configuration = new Configuration();
        configuration.preverify = true;

        AppView appView = new AppView();
        KotlinAnnotationStripper stripper = new KotlinAnnotationStripper(configuration);

        // Act & Assert
        assertDoesNotThrow(() -> stripper.execute(appView),
            "execute() should handle preverify configuration");
    }

    /**
     * Tests execute() with allowAccessModification enabled.
     * Verifies that access modification configuration doesn't affect execution.
     */
    @Test
    public void testExecuteWithAllowAccessModification() {
        // Arrange
        Configuration configuration = new Configuration();
        configuration.allowAccessModification = true;

        AppView appView = new AppView();
        KotlinAnnotationStripper stripper = new KotlinAnnotationStripper(configuration);

        // Act & Assert
        assertDoesNotThrow(() -> stripper.execute(appView),
            "execute() should handle allowAccessModification configuration");
    }

    /**
     * Tests execute() with a complex configuration combining multiple options.
     * Verifies that the method handles realistic configuration scenarios.
     */
    @Test
    public void testExecuteWithComplexConfiguration() {
        // Arrange
        Configuration configuration = new Configuration();
        configuration.shrink = true;
        configuration.optimize = true;
        configuration.obfuscate = false;
        configuration.verbose = true;
        configuration.keepKotlinMetadata = false;
        configuration.preverify = false;
        configuration.allowAccessModification = true;

        AppView appView = new AppView();
        KotlinAnnotationStripper stripper = new KotlinAnnotationStripper(configuration);

        // Act & Assert
        assertDoesNotThrow(() -> stripper.execute(appView),
            "execute() should handle complex configuration");
    }
}
