package proguard.util;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import proguard.Configuration;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for {@link PrintWriterUtil}.
 * Tests all methods with focus on branch and condition coverage.
 */
public class PrintWriterUtilClaudeTest {

    @TempDir
    Path tempDir;

    // ========== Tests for createPrintWriterOut(File) ==========

    /**
     * Tests createPrintWriterOut with null file (STD_OUT).
     * Should return a PrintWriter wrapping System.out.
     */
    @Test
    public void testCreatePrintWriterOut_StdOut() throws Exception {
        // Act
        PrintWriter writer = PrintWriterUtil.createPrintWriterOut(Configuration.STD_OUT);

        // Assert
        assertNotNull(writer, "PrintWriter should not be null");
        writer.println("test");
        writer.flush();
        // No exception should be thrown
    }

    /**
     * Tests createPrintWriterOut with a valid file.
     * Should create a new file and return a PrintWriter.
     */
    @Test
    public void testCreatePrintWriterOut_ValidFile() throws Exception {
        // Arrange
        File outputFile = tempDir.resolve("test_output.txt").toFile();

        // Act
        PrintWriter writer = PrintWriterUtil.createPrintWriterOut(outputFile);
        writer.println("Hello World");
        writer.close();

        // Assert
        assertTrue(outputFile.exists(), "Output file should exist");
        String content = new String(Files.readAllBytes(outputFile.toPath()), StandardCharsets.UTF_8);
        assertTrue(content.contains("Hello World"), "File should contain written content");
    }

    /**
     * Tests createPrintWriterOut with a file in a non-existent directory.
     * Should throw FileNotFoundException.
     */
    @Test
    public void testCreatePrintWriterOut_NonExistentDirectory() {
        // Arrange
        File outputFile = new File("/nonexistent/directory/test.txt");

        // Act & Assert
        assertThrows(FileNotFoundException.class, () -> {
            PrintWriterUtil.createPrintWriterOut(outputFile);
        });
    }

    // ========== Tests for createPrintWriterOut(File, boolean) ==========

    /**
     * Tests createPrintWriterOut with append=false.
     * Should overwrite existing file.
     */
    @Test
    public void testCreatePrintWriterOut_WithAppendFalse() throws Exception {
        // Arrange
        File outputFile = tempDir.resolve("test_append_false.txt").toFile();
        Files.write(outputFile.toPath(), "Initial content".getBytes(StandardCharsets.UTF_8));

        // Act
        PrintWriter writer = PrintWriterUtil.createPrintWriterOut(outputFile, false);
        writer.println("New content");
        writer.close();

        // Assert
        String content = new String(Files.readAllBytes(outputFile.toPath()), StandardCharsets.UTF_8);
        assertFalse(content.contains("Initial content"), "Initial content should be overwritten");
        assertTrue(content.contains("New content"), "File should contain new content");
    }

    /**
     * Tests createPrintWriterOut with append=true.
     * Should append to existing file.
     */
    @Test
    public void testCreatePrintWriterOut_WithAppendTrue() throws Exception {
        // Arrange
        File outputFile = tempDir.resolve("test_append_true.txt").toFile();
        Files.write(outputFile.toPath(), "Initial content\n".getBytes(StandardCharsets.UTF_8));

        // Act
        PrintWriter writer = PrintWriterUtil.createPrintWriterOut(outputFile, true);
        writer.println("Appended content");
        writer.close();

        // Assert
        String content = new String(Files.readAllBytes(outputFile.toPath()), StandardCharsets.UTF_8);
        assertTrue(content.contains("Initial content"), "Initial content should be preserved");
        assertTrue(content.contains("Appended content"), "File should contain appended content");
    }

    /**
     * Tests createPrintWriterOut with STD_OUT and append=true.
     * Should return console writer regardless of append parameter.
     */
    @Test
    public void testCreatePrintWriterOut_StdOut_WithAppend() throws Exception {
        // Act
        PrintWriter writer = PrintWriterUtil.createPrintWriterOut(Configuration.STD_OUT, true);

        // Assert
        assertNotNull(writer, "PrintWriter should not be null");
        writer.println("test");
        writer.flush();
    }

    // ========== Tests for createPrintWriterErr(File) ==========

    /**
     * Tests createPrintWriterErr with STD_OUT.
     * Should return a PrintWriter wrapping System.err.
     */
    @Test
    public void testCreatePrintWriterErr_StdOut() throws Exception {
        // Act
        PrintWriter writer = PrintWriterUtil.createPrintWriterErr(Configuration.STD_OUT);

        // Assert
        assertNotNull(writer, "PrintWriter should not be null");
        writer.println("test error");
        writer.flush();
    }

    /**
     * Tests createPrintWriterErr with a valid file.
     * Should create a new file and return a PrintWriter.
     */
    @Test
    public void testCreatePrintWriterErr_ValidFile() throws Exception {
        // Arrange
        File outputFile = tempDir.resolve("test_error.txt").toFile();

        // Act
        PrintWriter writer = PrintWriterUtil.createPrintWriterErr(outputFile);
        writer.println("Error message");
        writer.close();

        // Assert
        assertTrue(outputFile.exists(), "Output file should exist");
        String content = new String(Files.readAllBytes(outputFile.toPath()), StandardCharsets.UTF_8);
        assertTrue(content.contains("Error message"), "File should contain error message");
    }

    /**
     * Tests createPrintWriterErr with a file in a non-existent directory.
     * Should throw FileNotFoundException.
     */
    @Test
    public void testCreatePrintWriterErr_NonExistentDirectory() {
        // Arrange
        File outputFile = new File("/nonexistent/directory/error.txt");

        // Act & Assert
        assertThrows(FileNotFoundException.class, () -> {
            PrintWriterUtil.createPrintWriterErr(outputFile);
        });
    }

    // ========== Tests for createPrintWriter(File, PrintWriter) ==========

    /**
     * Tests createPrintWriter with STD_OUT.
     * Should return the console PrintWriter.
     */
    @Test
    public void testCreatePrintWriter_StdOut_WithConsole() throws Exception {
        // Arrange
        PrintWriter console = new PrintWriter(System.out, true);

        // Act
        PrintWriter writer = PrintWriterUtil.createPrintWriter(Configuration.STD_OUT, console);

        // Assert
        assertSame(console, writer, "Should return the same console PrintWriter");
    }

    /**
     * Tests createPrintWriter with a valid file.
     * Should create file and ignore console parameter.
     */
    @Test
    public void testCreatePrintWriter_ValidFile_WithConsole() throws Exception {
        // Arrange
        File outputFile = tempDir.resolve("test_console.txt").toFile();
        PrintWriter console = new PrintWriter(System.out, true);

        // Act
        PrintWriter writer = PrintWriterUtil.createPrintWriter(outputFile, console);
        writer.println("File content");
        writer.close();

        // Assert
        assertNotSame(console, writer, "Should not return the console PrintWriter");
        assertTrue(outputFile.exists(), "Output file should exist");
        String content = new String(Files.readAllBytes(outputFile.toPath()), StandardCharsets.UTF_8);
        assertTrue(content.contains("File content"), "File should contain written content");
    }

    /**
     * Tests createPrintWriter with null console and STD_OUT.
     * Should return null since STD_OUT returns the console parameter.
     */
    @Test
    public void testCreatePrintWriter_StdOut_WithNullConsole() throws Exception {
        // Act
        PrintWriter writer = PrintWriterUtil.createPrintWriter(Configuration.STD_OUT, null);

        // Assert
        assertNull(writer, "Should return null when console is null and file is STD_OUT");
    }

    // ========== Tests for createPrintWriter(File, PrintWriter, boolean) ==========

    /**
     * Tests createPrintWriter with STD_OUT and append=false.
     * Should return console writer regardless of append parameter.
     */
    @Test
    public void testCreatePrintWriter_StdOut_WithConsole_AppendFalse() throws Exception {
        // Arrange
        PrintWriter console = new PrintWriter(System.out, true);

        // Act
        PrintWriter writer = PrintWriterUtil.createPrintWriter(Configuration.STD_OUT, console, false);

        // Assert
        assertSame(console, writer, "Should return the same console PrintWriter");
    }

    /**
     * Tests createPrintWriter with STD_OUT and append=true.
     * Should return console writer regardless of append parameter.
     */
    @Test
    public void testCreatePrintWriter_StdOut_WithConsole_AppendTrue() throws Exception {
        // Arrange
        PrintWriter console = new PrintWriter(System.out, true);

        // Act
        PrintWriter writer = PrintWriterUtil.createPrintWriter(Configuration.STD_OUT, console, true);

        // Assert
        assertSame(console, writer, "Should return the same console PrintWriter");
    }

    /**
     * Tests createPrintWriter with a file and append=false.
     * Should overwrite existing file.
     */
    @Test
    public void testCreatePrintWriter_ValidFile_AppendFalse() throws Exception {
        // Arrange
        File outputFile = tempDir.resolve("test_append_false2.txt").toFile();
        Files.write(outputFile.toPath(), "Original".getBytes(StandardCharsets.UTF_8));
        PrintWriter console = new PrintWriter(System.out, true);

        // Act
        PrintWriter writer = PrintWriterUtil.createPrintWriter(outputFile, console, false);
        writer.println("Replacement");
        writer.close();

        // Assert
        String content = new String(Files.readAllBytes(outputFile.toPath()), StandardCharsets.UTF_8);
        assertFalse(content.contains("Original"), "Original content should be overwritten");
        assertTrue(content.contains("Replacement"), "File should contain new content");
    }

    /**
     * Tests createPrintWriter with a file and append=true.
     * Should append to existing file.
     */
    @Test
    public void testCreatePrintWriter_ValidFile_AppendTrue() throws Exception {
        // Arrange
        File outputFile = tempDir.resolve("test_append_true2.txt").toFile();
        Files.write(outputFile.toPath(), "Original\n".getBytes(StandardCharsets.UTF_8));
        PrintWriter console = new PrintWriter(System.out, true);

        // Act
        PrintWriter writer = PrintWriterUtil.createPrintWriter(outputFile, console, true);
        writer.println("Addition");
        writer.close();

        // Assert
        String content = new String(Files.readAllBytes(outputFile.toPath()), StandardCharsets.UTF_8);
        assertTrue(content.contains("Original"), "Original content should be preserved");
        assertTrue(content.contains("Addition"), "File should contain appended content");
    }

    /**
     * Tests createPrintWriter with a file that doesn't exist and append=true.
     * Should create the file (append mode creates file if it doesn't exist).
     */
    @Test
    public void testCreatePrintWriter_NonExistentFile_AppendTrue() throws Exception {
        // Arrange
        File outputFile = tempDir.resolve("new_file.txt").toFile();
        PrintWriter console = new PrintWriter(System.out, true);

        // Act
        PrintWriter writer = PrintWriterUtil.createPrintWriter(outputFile, console, true);
        writer.println("New content");
        writer.close();

        // Assert
        assertTrue(outputFile.exists(), "File should be created");
        String content = new String(Files.readAllBytes(outputFile.toPath()), StandardCharsets.UTF_8);
        assertTrue(content.contains("New content"), "File should contain written content");
    }

    // ========== Tests for closePrintWriter(File, PrintWriter) ==========

    /**
     * Tests closePrintWriter with STD_OUT.
     * Should flush but not close the writer.
     */
    @Test
    public void testClosePrintWriter_StdOut() throws Exception {
        // Arrange
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintWriter console = new PrintWriter(baos, false); // auto-flush disabled
        console.println("test");

        // Act
        PrintWriterUtil.closePrintWriter(Configuration.STD_OUT, console);

        // Assert
        assertTrue(baos.size() > 0, "Content should be flushed");
        // Verify writer is not closed by writing again
        console.println("after close");
        console.flush();
        String content = baos.toString();
        assertTrue(content.contains("after close"), "Writer should not be closed, still writable");
    }

    /**
     * Tests closePrintWriter with a real file.
     * Should close the writer.
     */
    @Test
    public void testClosePrintWriter_RealFile() throws Exception {
        // Arrange
        File outputFile = tempDir.resolve("test_close.txt").toFile();
        PrintWriter writer = PrintWriterUtil.createPrintWriterOut(outputFile);
        writer.println("content");

        // Act
        PrintWriterUtil.closePrintWriter(outputFile, writer);

        // Assert
        // Verify file was written
        assertTrue(outputFile.exists(), "File should exist");
        String content = new String(Files.readAllBytes(outputFile.toPath()), StandardCharsets.UTF_8);
        assertTrue(content.contains("content"), "File should contain written content");
    }

    /**
     * Tests closePrintWriter with null writer.
     * Should not throw an exception (but may throw NullPointerException, depending on implementation).
     */
    @Test
    public void testClosePrintWriter_NullWriter() {
        // Arrange
        File outputFile = tempDir.resolve("dummy.txt").toFile();

        // Act & Assert
        assertThrows(NullPointerException.class, () -> {
            PrintWriterUtil.closePrintWriter(outputFile, null);
        });
    }

    /**
     * Tests closePrintWriter with STD_OUT and null writer.
     * Should throw NullPointerException when trying to flush null writer.
     */
    @Test
    public void testClosePrintWriter_StdOut_NullWriter() {
        // Act & Assert
        assertThrows(NullPointerException.class, () -> {
            PrintWriterUtil.closePrintWriter(Configuration.STD_OUT, null);
        });
    }

    // ========== Tests for fileName(File) ==========

    /**
     * Tests fileName with STD_OUT.
     * Should return "standard output".
     */
    @Test
    public void testFileName_StdOut() {
        // Act
        String name = PrintWriterUtil.fileName(Configuration.STD_OUT);

        // Assert
        assertEquals("standard output", name, "STD_OUT should return 'standard output'");
    }

    /**
     * Tests fileName with a valid file.
     * Should return canonical path of the file.
     */
    @Test
    public void testFileName_ValidFile() throws Exception {
        // Arrange
        File file = tempDir.resolve("test.txt").toFile();
        Files.write(file.toPath(), "test".getBytes());

        // Act
        String name = PrintWriterUtil.fileName(file);

        // Assert
        assertNotNull(name, "File name should not be null");
        assertEquals(file.getCanonicalPath(), name, "Should return canonical path");
    }

    /**
     * Tests fileName with a file that has relative path.
     * Should return canonical path (absolute path).
     */
    @Test
    public void testFileName_RelativePath() throws Exception {
        // Arrange
        File file = new File("test_relative.txt");

        // Act
        String name = PrintWriterUtil.fileName(file);

        // Assert
        assertNotNull(name, "File name should not be null");
        assertTrue(name.contains("test_relative.txt"), "Should contain file name");
    }

    /**
     * Tests fileName with a non-existent file.
     * Should still return path (falls back to getPath() if getCanonicalPath() fails).
     */
    @Test
    public void testFileName_NonExistentFile() {
        // Arrange
        File file = new File("/nonexistent/path/to/file.txt");

        // Act
        String name = PrintWriterUtil.fileName(file);

        // Assert
        assertNotNull(name, "File name should not be null");
        assertTrue(name.contains("file.txt"), "Should contain file name");
    }

    /**
     * Tests fileName with a file containing special characters.
     * Should handle special characters in path.
     */
    @Test
    public void testFileName_SpecialCharacters() throws Exception {
        // Arrange
        File file = tempDir.resolve("test file with spaces.txt").toFile();
        Files.write(file.toPath(), "test".getBytes());

        // Act
        String name = PrintWriterUtil.fileName(file);

        // Assert
        assertNotNull(name, "File name should not be null");
        assertTrue(name.contains("test file with spaces.txt"), "Should handle spaces in file name");
    }

    /**
     * Tests fileName with a directory.
     * Should return canonical path of the directory.
     */
    @Test
    public void testFileName_Directory() throws Exception {
        // Arrange
        File dir = tempDir.resolve("testdir").toFile();
        dir.mkdir();

        // Act
        String name = PrintWriterUtil.fileName(dir);

        // Assert
        assertNotNull(name, "Directory name should not be null");
        assertEquals(dir.getCanonicalPath(), name, "Should return canonical path of directory");
    }

    // ========== Integration Tests ==========

    /**
     * Integration test: create writer, write content, close it, verify file.
     */
    @Test
    public void testIntegration_CreateWriteClose() throws Exception {
        // Arrange
        File outputFile = tempDir.resolve("integration_test.txt").toFile();

        // Act
        PrintWriter writer = PrintWriterUtil.createPrintWriterOut(outputFile);
        writer.println("Line 1");
        writer.println("Line 2");
        PrintWriterUtil.closePrintWriter(outputFile, writer);

        // Assert
        assertTrue(outputFile.exists(), "File should exist");
        String content = new String(Files.readAllBytes(outputFile.toPath()), StandardCharsets.UTF_8);
        assertTrue(content.contains("Line 1"), "File should contain Line 1");
        assertTrue(content.contains("Line 2"), "File should contain Line 2");
    }

    /**
     * Integration test: append to file multiple times.
     */
    @Test
    public void testIntegration_MultipleAppends() throws Exception {
        // Arrange
        File outputFile = tempDir.resolve("multiple_appends.txt").toFile();

        // Act - First write
        PrintWriter writer1 = PrintWriterUtil.createPrintWriterOut(outputFile, false);
        writer1.println("First");
        PrintWriterUtil.closePrintWriter(outputFile, writer1);

        // Act - First append
        PrintWriter writer2 = PrintWriterUtil.createPrintWriterOut(outputFile, true);
        writer2.println("Second");
        PrintWriterUtil.closePrintWriter(outputFile, writer2);

        // Act - Second append
        PrintWriter writer3 = PrintWriterUtil.createPrintWriterOut(outputFile, true);
        writer3.println("Third");
        PrintWriterUtil.closePrintWriter(outputFile, writer3);

        // Assert
        String content = new String(Files.readAllBytes(outputFile.toPath()), StandardCharsets.UTF_8);
        assertTrue(content.contains("First"), "File should contain First");
        assertTrue(content.contains("Second"), "File should contain Second");
        assertTrue(content.contains("Third"), "File should contain Third");
    }

    /**
     * Integration test: STD_OUT workflow.
     */
    @Test
    public void testIntegration_StdOutWorkflow() throws Exception {
        // Act
        PrintWriter writer = PrintWriterUtil.createPrintWriterOut(Configuration.STD_OUT);
        writer.println("Test to stdout");
        PrintWriterUtil.closePrintWriter(Configuration.STD_OUT, writer);
        String fileName = PrintWriterUtil.fileName(Configuration.STD_OUT);

        // Assert
        assertEquals("standard output", fileName, "Should identify as standard output");
        // No exception should be thrown
    }

    /**
     * Tests that UTF-8 encoding is used for file output.
     */
    @Test
    public void testUTF8Encoding() throws Exception {
        // Arrange
        File outputFile = tempDir.resolve("utf8_test.txt").toFile();
        String utf8Content = "Hello 世界 café";

        // Act
        PrintWriter writer = PrintWriterUtil.createPrintWriterOut(outputFile);
        writer.println(utf8Content);
        writer.close();

        // Assert
        byte[] bytes = Files.readAllBytes(outputFile.toPath());
        String readContent = new String(bytes, StandardCharsets.UTF_8);
        assertTrue(readContent.contains("世界"), "Should correctly handle Chinese characters");
        assertTrue(readContent.contains("café"), "Should correctly handle accented characters");
    }

    /**
     * Tests that createPrintWriterErr creates the same type of writer as createPrintWriterOut
     * for file output (they should behave identically for file output).
     */
    @Test
    public void testCreatePrintWriterErr_BehavesLikeOut_ForFiles() throws Exception {
        // Arrange
        File outFile = tempDir.resolve("out.txt").toFile();
        File errFile = tempDir.resolve("err.txt").toFile();
        String testContent = "Test content";

        // Act
        PrintWriter outWriter = PrintWriterUtil.createPrintWriterOut(outFile);
        outWriter.println(testContent);
        outWriter.close();

        PrintWriter errWriter = PrintWriterUtil.createPrintWriterErr(errFile);
        errWriter.println(testContent);
        errWriter.close();

        // Assert
        String outContent = new String(Files.readAllBytes(outFile.toPath()), StandardCharsets.UTF_8);
        String errContent = new String(Files.readAllBytes(errFile.toPath()), StandardCharsets.UTF_8);
        assertEquals(outContent, errContent, "Both methods should create identical file content");
    }
}
