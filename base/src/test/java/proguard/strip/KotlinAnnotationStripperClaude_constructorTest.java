package proguard.strip;

import org.junit.jupiter.api.Test;
import proguard.ClassPath;
import proguard.ClassPathEntry;
import proguard.Configuration;

import java.io.File;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for {@link KotlinAnnotationStripper} constructor.
 * Tests KotlinAnnotationStripper(Configuration) constructor.
 */
public class KotlinAnnotationStripperClaude_constructorTest {

    /**
     * Tests the constructor KotlinAnnotationStripper(Configuration) with a valid Configuration object.
     * Verifies that the stripper can be instantiated with a proper configuration.
     */
    @Test
    public void testConstructorWithValidConfiguration() {
        // Arrange - Create a valid configuration
        Configuration configuration = new Configuration();

        // Act - Create stripper with the configuration
        KotlinAnnotationStripper stripper = new KotlinAnnotationStripper(configuration);

        // Assert - Verify the stripper was created successfully
        assertNotNull(stripper, "KotlinAnnotationStripper should be instantiated successfully");
    }

    /**
     * Tests the constructor KotlinAnnotationStripper(Configuration) with a null Configuration.
     * The constructor accepts null and the stripper object should still be created,
     * though calling execute() would likely fail.
     */
    @Test
    public void testConstructorWithNullConfiguration() {
        // Act - Create stripper with null configuration
        KotlinAnnotationStripper stripper = new KotlinAnnotationStripper(null);

        // Assert - Verify the stripper was created (constructor doesn't validate null)
        assertNotNull(stripper, "KotlinAnnotationStripper should be instantiated even with null configuration");
    }

    /**
     * Tests the constructor KotlinAnnotationStripper(Configuration) with a configuration
     * containing programJars.
     * Verifies that the stripper can handle a configuration with program jars.
     */
    @Test
    public void testConstructorWithConfigurationContainingProgramJars() {
        // Arrange - Create a configuration with program jars
        Configuration configuration = new Configuration();
        configuration.programJars = new ClassPath();
        configuration.programJars.add(new ClassPathEntry(new File("input.jar"), false));

        // Act - Create stripper with the configuration
        KotlinAnnotationStripper stripper = new KotlinAnnotationStripper(configuration);

        // Assert - Verify the stripper was created successfully
        assertNotNull(stripper, "KotlinAnnotationStripper should handle configuration with program jars");
    }

    /**
     * Tests the constructor KotlinAnnotationStripper(Configuration) with a configuration
     * containing libraryJars.
     * Verifies that the stripper can handle a configuration with library jars.
     */
    @Test
    public void testConstructorWithConfigurationContainingLibraryJars() {
        // Arrange - Create a configuration with library jars
        Configuration configuration = new Configuration();
        configuration.libraryJars = new ClassPath();
        configuration.libraryJars.add(new ClassPathEntry(new File("library.jar"), false));

        // Act - Create stripper with the configuration
        KotlinAnnotationStripper stripper = new KotlinAnnotationStripper(configuration);

        // Assert - Verify the stripper was created successfully
        assertNotNull(stripper, "KotlinAnnotationStripper should handle configuration with library jars");
    }

    /**
     * Tests the constructor KotlinAnnotationStripper(Configuration) with a configuration
     * containing both programJars and libraryJars.
     * Verifies that the stripper can handle a complex configuration.
     */
    @Test
    public void testConstructorWithConfigurationContainingBothJarTypes() {
        // Arrange - Create a configuration with both program and library jars
        Configuration configuration = new Configuration();
        configuration.programJars = new ClassPath();
        configuration.programJars.add(new ClassPathEntry(new File("input.jar"), false));
        configuration.programJars.add(new ClassPathEntry(new File("output.jar"), true));
        configuration.libraryJars = new ClassPath();
        configuration.libraryJars.add(new ClassPathEntry(new File("library.jar"), false));

        // Act - Create stripper with the configuration
        KotlinAnnotationStripper stripper = new KotlinAnnotationStripper(configuration);

        // Assert - Verify the stripper was created successfully
        assertNotNull(stripper, "KotlinAnnotationStripper should handle configuration with both jar types");
    }

    /**
     * Tests the constructor KotlinAnnotationStripper(Configuration) with an empty configuration.
     * Verifies that the stripper can be instantiated with a default/empty configuration.
     */
    @Test
    public void testConstructorWithEmptyConfiguration() {
        // Arrange - Create an empty configuration
        Configuration configuration = new Configuration();

        // Act - Create stripper with the empty configuration
        KotlinAnnotationStripper stripper = new KotlinAnnotationStripper(configuration);

        // Assert - Verify the stripper was created successfully
        assertNotNull(stripper, "KotlinAnnotationStripper should handle empty configuration");
    }

    /**
     * Tests the constructor KotlinAnnotationStripper(Configuration) with a configuration
     * containing various settings.
     * Verifies that the stripper can handle a configuration with multiple settings.
     */
    @Test
    public void testConstructorWithConfigurationContainingVariousSettings() {
        // Arrange - Create a configuration with various settings
        Configuration configuration = new Configuration();
        configuration.verbose = true;
        configuration.obfuscate = true;
        configuration.shrink = true;
        configuration.optimize = true;

        // Act - Create stripper with the configuration
        KotlinAnnotationStripper stripper = new KotlinAnnotationStripper(configuration);

        // Assert - Verify the stripper was created successfully
        assertNotNull(stripper, "KotlinAnnotationStripper should handle configuration with various settings");
    }

    /**
     * Tests that multiple KotlinAnnotationStripper instances can be created independently.
     * Verifies that each stripper instance is independent.
     */
    @Test
    public void testMultipleStripperInstances() {
        // Arrange - Create two different configurations
        Configuration configuration1 = new Configuration();
        configuration1.verbose = true;

        Configuration configuration2 = new Configuration();
        configuration2.obfuscate = true;

        // Act - Create two stripper instances
        KotlinAnnotationStripper stripper1 = new KotlinAnnotationStripper(configuration1);
        KotlinAnnotationStripper stripper2 = new KotlinAnnotationStripper(configuration2);

        // Assert - Verify both strippers were created successfully
        assertNotNull(stripper1, "First stripper should be created");
        assertNotNull(stripper2, "Second stripper should be created");
        assertNotSame(stripper1, stripper2, "Stripper instances should be different objects");
    }

    /**
     * Tests the constructor KotlinAnnotationStripper(Configuration) with the same configuration
     * object used to create multiple strippers.
     * Verifies that the same configuration can be used for multiple strippers.
     */
    @Test
    public void testMultipleStrippersWithSameConfiguration() {
        // Arrange - Create a single configuration
        Configuration configuration = new Configuration();
        configuration.programJars = new ClassPath();
        configuration.programJars.add(new ClassPathEntry(new File("input.jar"), false));

        // Act - Create two stripper instances with the same configuration
        KotlinAnnotationStripper stripper1 = new KotlinAnnotationStripper(configuration);
        KotlinAnnotationStripper stripper2 = new KotlinAnnotationStripper(configuration);

        // Assert - Verify both strippers were created successfully
        assertNotNull(stripper1, "First stripper should be created");
        assertNotNull(stripper2, "Second stripper should be created");
        assertNotSame(stripper1, stripper2, "Stripper instances should be different objects");
    }

    /**
     * Tests the constructor KotlinAnnotationStripper(Configuration) with a configuration
     * containing multiple program jars.
     * Verifies that the stripper can handle a configuration with multiple entries.
     */
    @Test
    public void testConstructorWithConfigurationContainingMultipleProgramJars() {
        // Arrange - Create a configuration with multiple program jars
        Configuration configuration = new Configuration();
        configuration.programJars = new ClassPath();
        configuration.programJars.add(new ClassPathEntry(new File("input1.jar"), false));
        configuration.programJars.add(new ClassPathEntry(new File("output1.jar"), true));
        configuration.programJars.add(new ClassPathEntry(new File("input2.jar"), false));
        configuration.programJars.add(new ClassPathEntry(new File("output2.jar"), true));

        // Act - Create stripper with the configuration
        KotlinAnnotationStripper stripper = new KotlinAnnotationStripper(configuration);

        // Assert - Verify the stripper was created successfully
        assertNotNull(stripper, "KotlinAnnotationStripper should handle configuration with multiple program jars");
    }

    /**
     * Tests the constructor KotlinAnnotationStripper(Configuration) with a configuration
     * containing multiple library jars.
     * Verifies that the stripper can handle a configuration with multiple library entries.
     */
    @Test
    public void testConstructorWithConfigurationContainingMultipleLibraryJars() {
        // Arrange - Create a configuration with multiple library jars
        Configuration configuration = new Configuration();
        configuration.libraryJars = new ClassPath();
        configuration.libraryJars.add(new ClassPathEntry(new File("library1.jar"), false));
        configuration.libraryJars.add(new ClassPathEntry(new File("library2.jar"), false));
        configuration.libraryJars.add(new ClassPathEntry(new File("library3.jar"), false));

        // Act - Create stripper with the configuration
        KotlinAnnotationStripper stripper = new KotlinAnnotationStripper(configuration);

        // Assert - Verify the stripper was created successfully
        assertNotNull(stripper, "KotlinAnnotationStripper should handle configuration with multiple library jars");
    }

    /**
     * Tests the constructor KotlinAnnotationStripper(Configuration) with a configuration
     * containing null programJars.
     * Verifies that the stripper can be instantiated with null programJars.
     */
    @Test
    public void testConstructorWithConfigurationContainingNullProgramJars() {
        // Arrange - Create a configuration with null programJars
        Configuration configuration = new Configuration();
        configuration.programJars = null;

        // Act - Create stripper with the configuration
        KotlinAnnotationStripper stripper = new KotlinAnnotationStripper(configuration);

        // Assert - Verify the stripper was created successfully
        assertNotNull(stripper, "KotlinAnnotationStripper should handle configuration with null programJars");
    }

    /**
     * Tests the constructor KotlinAnnotationStripper(Configuration) with a configuration
     * containing empty ClassPaths.
     * Verifies that the stripper can handle a configuration with empty but non-null class paths.
     */
    @Test
    public void testConstructorWithConfigurationContainingEmptyClassPaths() {
        // Arrange - Create a configuration with empty class paths
        Configuration configuration = new Configuration();
        configuration.programJars = new ClassPath();
        configuration.libraryJars = new ClassPath();

        // Act - Create stripper with the configuration
        KotlinAnnotationStripper stripper = new KotlinAnnotationStripper(configuration);

        // Assert - Verify the stripper was created successfully
        assertNotNull(stripper, "KotlinAnnotationStripper should handle configuration with empty class paths");
    }

    /**
     * Tests the constructor KotlinAnnotationStripper(Configuration) with a configuration
     * containing all major properties set.
     * Verifies that the stripper can handle a fully populated configuration.
     */
    @Test
    public void testConstructorWithFullyPopulatedConfiguration() {
        // Arrange - Create a fully populated configuration
        Configuration configuration = new Configuration();
        configuration.programJars = new ClassPath();
        configuration.programJars.add(new ClassPathEntry(new File("input.jar"), false));
        configuration.programJars.add(new ClassPathEntry(new File("output.jar"), true));
        configuration.libraryJars = new ClassPath();
        configuration.libraryJars.add(new ClassPathEntry(new File("library.jar"), false));
        configuration.verbose = true;
        configuration.obfuscate = true;
        configuration.shrink = true;
        configuration.optimize = true;
        configuration.useMixedCaseClassNames = true;

        // Act - Create stripper with the configuration
        KotlinAnnotationStripper stripper = new KotlinAnnotationStripper(configuration);

        // Assert - Verify the stripper was created successfully
        assertNotNull(stripper, "KotlinAnnotationStripper should handle fully populated configuration");
    }
}
