package proguard.util;

import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for {@link HashUtil}.
 * Tests all hashing methods with focus on branch and condition coverage.
 */
public class HashUtilClaudeTest {

    // ========== Tests for hashFnv1a32_UTF8(String) ==========

    /**
     * Tests hashFnv1a32_UTF8 with an empty string.
     * Should return the FNV initial hash value since no bytes are processed.
     */
    @Test
    public void testHashFnv1a32_UTF8_EmptyString() {
        // Act
        int hash = HashUtil.hashFnv1a32_UTF8("");

        // Assert
        assertEquals(HashUtil.FNV_HASH_INIT, hash,
                "Empty string should return the FNV initial hash value");
    }

    /**
     * Tests hashFnv1a32_UTF8 with a single character.
     */
    @Test
    public void testHashFnv1a32_UTF8_SingleCharacter() {
        // Act
        int hash = HashUtil.hashFnv1a32_UTF8("a");

        // Assert
        // Manually compute expected: FNV_HASH_INIT ^ 'a' (0x61) * FNV_HASH_PRIME
        int expected = (HashUtil.FNV_HASH_INIT ^ 0x61) * HashUtil.FNV_HASH_PRIME;
        assertEquals(expected, hash,
                "Single character hash should match expected FNV-1a computation");
    }

    /**
     * Tests hashFnv1a32_UTF8 with a simple ASCII string.
     */
    @Test
    public void testHashFnv1a32_UTF8_ASCIIString() {
        // Act
        int hash = HashUtil.hashFnv1a32_UTF8("hello");

        // Assert
        assertNotEquals(0, hash, "Hash should not be zero");
        assertNotEquals(HashUtil.FNV_HASH_INIT, hash, "Hash should differ from initial value");
    }

    /**
     * Tests hashFnv1a32_UTF8 with a string containing UTF-8 multi-byte characters.
     */
    @Test
    public void testHashFnv1a32_UTF8_MultiByte() {
        // Act
        int hash = HashUtil.hashFnv1a32_UTF8("café");

        // Assert
        assertNotEquals(0, hash, "Hash should not be zero");
        // Verify it's different from ASCII-only version
        int hashAscii = HashUtil.hashFnv1a32_UTF8("cafe");
        assertNotEquals(hashAscii, hash, "UTF-8 multi-byte string should have different hash than ASCII equivalent");
    }

    /**
     * Tests hashFnv1a32_UTF8 with emoji characters.
     */
    @Test
    public void testHashFnv1a32_UTF8_Emoji() {
        // Act
        int hash = HashUtil.hashFnv1a32_UTF8("😀");

        // Assert
        assertNotEquals(0, hash, "Hash of emoji should not be zero");
        assertNotEquals(HashUtil.FNV_HASH_INIT, hash, "Hash should differ from initial value");
    }

    /**
     * Tests that hashFnv1a32_UTF8 is deterministic.
     * Same input should always produce same output.
     */
    @Test
    public void testHashFnv1a32_UTF8_Deterministic() {
        // Arrange
        String input = "test string";

        // Act
        int hash1 = HashUtil.hashFnv1a32_UTF8(input);
        int hash2 = HashUtil.hashFnv1a32_UTF8(input);

        // Assert
        assertEquals(hash1, hash2, "Same input should produce same hash");
    }

    /**
     * Tests that different strings produce different hashes.
     */
    @Test
    public void testHashFnv1a32_UTF8_DifferentStrings() {
        // Act
        int hash1 = HashUtil.hashFnv1a32_UTF8("string1");
        int hash2 = HashUtil.hashFnv1a32_UTF8("string2");

        // Assert
        assertNotEquals(hash1, hash2, "Different strings should produce different hashes");
    }

    /**
     * Tests that strings differing only in case produce different hashes.
     */
    @Test
    public void testHashFnv1a32_UTF8_CaseSensitive() {
        // Act
        int hashLower = HashUtil.hashFnv1a32_UTF8("test");
        int hashUpper = HashUtil.hashFnv1a32_UTF8("TEST");

        // Assert
        assertNotEquals(hashLower, hashUpper, "Hash should be case-sensitive");
    }

    // ========== Tests for hash(String, int) ==========

    /**
     * Tests hash with an empty string and default FNV initial value.
     */
    @Test
    public void testHash_String_EmptyStringDefaultInit() {
        // Act
        int hash = HashUtil.hash("", HashUtil.FNV_HASH_INIT);

        // Assert
        assertEquals(HashUtil.FNV_HASH_INIT, hash,
                "Empty string with default init should return the initial value");
    }

    /**
     * Tests hash with an empty string and custom initial value.
     */
    @Test
    public void testHash_String_EmptyStringCustomInit() {
        // Arrange
        int customInit = 12345;

        // Act
        int hash = HashUtil.hash("", customInit);

        // Assert
        assertEquals(customInit, hash,
                "Empty string with custom init should return the custom initial value");
    }

    /**
     * Tests hash with a non-empty string and custom initial value.
     */
    @Test
    public void testHash_String_CustomInit() {
        // Arrange
        int customInit = 42;
        String input = "test";

        // Act
        int hash = HashUtil.hash(input, customInit);
        int hashDefault = HashUtil.hash(input, HashUtil.FNV_HASH_INIT);

        // Assert
        assertNotEquals(hashDefault, hash,
                "Hash with custom init should differ from hash with default init");
    }

    /**
     * Tests hash with same string but different initial values produces different results.
     */
    @Test
    public void testHash_String_DifferentInitValues() {
        // Arrange
        String input = "test";

        // Act
        int hash1 = HashUtil.hash(input, 100);
        int hash2 = HashUtil.hash(input, 200);

        // Assert
        assertNotEquals(hash1, hash2,
                "Same string with different init values should produce different hashes");
    }

    /**
     * Tests hash with UTF-8 string and custom init.
     */
    @Test
    public void testHash_String_UTF8WithCustomInit() {
        // Arrange
        String utf8String = "日本語";

        // Act
        int hash = HashUtil.hash(utf8String, 999);

        // Assert
        assertNotEquals(999, hash, "Hash should be computed, not just return init value");
    }

    /**
     * Tests that hash(String, int) is deterministic with same inputs.
     */
    @Test
    public void testHash_String_Deterministic() {
        // Arrange
        String input = "deterministic test";
        int init = 555;

        // Act
        int hash1 = HashUtil.hash(input, init);
        int hash2 = HashUtil.hash(input, init);

        // Assert
        assertEquals(hash1, hash2, "Same input and init should produce same hash");
    }

    /**
     * Tests that hash(String, FNV_HASH_INIT) equals hashFnv1a32_UTF8(String).
     */
    @Test
    public void testHash_String_EquivalenceWithHashFnv1a32UTF8() {
        // Arrange
        String input = "equivalence test";

        // Act
        int hash1 = HashUtil.hash(input, HashUtil.FNV_HASH_INIT);
        int hash2 = HashUtil.hashFnv1a32_UTF8(input);

        // Assert
        assertEquals(hash1, hash2,
                "hash(String, FNV_HASH_INIT) should equal hashFnv1a32_UTF8(String)");
    }

    // ========== Tests for hashFnv1a32(byte[]) ==========

    /**
     * Tests hashFnv1a32 with an empty byte array.
     */
    @Test
    public void testHashFnv1a32_EmptyArray() {
        // Arrange
        byte[] emptyArray = new byte[0];

        // Act
        int hash = HashUtil.hashFnv1a32(emptyArray);

        // Assert
        assertEquals(HashUtil.FNV_HASH_INIT, hash,
                "Empty byte array should return the FNV initial hash value");
    }

    /**
     * Tests hashFnv1a32 with a single byte.
     */
    @Test
    public void testHashFnv1a32_SingleByte() {
        // Arrange
        byte[] data = new byte[]{0x61}; // 'a'

        // Act
        int hash = HashUtil.hashFnv1a32(data);

        // Assert
        int expected = (HashUtil.FNV_HASH_INIT ^ 0x61) * HashUtil.FNV_HASH_PRIME;
        assertEquals(expected, hash,
                "Single byte hash should match expected FNV-1a computation");
    }

    /**
     * Tests hashFnv1a32 with multiple bytes.
     */
    @Test
    public void testHashFnv1a32_MultipleBytes() {
        // Arrange
        byte[] data = "hello".getBytes(StandardCharsets.UTF_8);

        // Act
        int hash = HashUtil.hashFnv1a32(data);

        // Assert
        assertNotEquals(0, hash, "Hash should not be zero");
        assertNotEquals(HashUtil.FNV_HASH_INIT, hash, "Hash should differ from initial value");
    }

    /**
     * Tests hashFnv1a32 with negative byte values.
     */
    @Test
    public void testHashFnv1a32_NegativeBytes() {
        // Arrange
        byte[] data = new byte[]{(byte) 0xFF, (byte) 0x80, (byte) 0xAB};

        // Act
        int hash = HashUtil.hashFnv1a32(data);

        // Assert
        assertNotEquals(0, hash, "Hash of negative bytes should not be zero");
        assertNotEquals(HashUtil.FNV_HASH_INIT, hash, "Hash should differ from initial value");
    }

    /**
     * Tests hashFnv1a32 with all zero bytes.
     */
    @Test
    public void testHashFnv1a32_AllZeroBytes() {
        // Arrange
        byte[] data = new byte[]{0x00, 0x00, 0x00};

        // Act
        int hash = HashUtil.hashFnv1a32(data);

        // Assert
        assertNotEquals(HashUtil.FNV_HASH_INIT, hash,
                "Hash of zero bytes should differ from initial value");
    }

    /**
     * Tests that hashFnv1a32 is deterministic.
     */
    @Test
    public void testHashFnv1a32_Deterministic() {
        // Arrange
        byte[] data = new byte[]{1, 2, 3, 4, 5};

        // Act
        int hash1 = HashUtil.hashFnv1a32(data);
        int hash2 = HashUtil.hashFnv1a32(data);

        // Assert
        assertEquals(hash1, hash2, "Same byte array should produce same hash");
    }

    /**
     * Tests that different byte arrays produce different hashes.
     */
    @Test
    public void testHashFnv1a32_DifferentArrays() {
        // Arrange
        byte[] data1 = new byte[]{1, 2, 3};
        byte[] data2 = new byte[]{1, 2, 4};

        // Act
        int hash1 = HashUtil.hashFnv1a32(data1);
        int hash2 = HashUtil.hashFnv1a32(data2);

        // Assert
        assertNotEquals(hash1, hash2, "Different byte arrays should produce different hashes");
    }

    /**
     * Tests that order matters in hash computation.
     */
    @Test
    public void testHashFnv1a32_OrderMatters() {
        // Arrange
        byte[] data1 = new byte[]{1, 2, 3};
        byte[] data2 = new byte[]{3, 2, 1};

        // Act
        int hash1 = HashUtil.hashFnv1a32(data1);
        int hash2 = HashUtil.hashFnv1a32(data2);

        // Assert
        assertNotEquals(hash1, hash2, "Different byte order should produce different hashes");
    }

    /**
     * Tests that hashFnv1a32(bytes) equals hash(bytes, FNV_HASH_INIT).
     */
    @Test
    public void testHashFnv1a32_EquivalenceWithHashByteArrayInit() {
        // Arrange
        byte[] data = "test data".getBytes(StandardCharsets.UTF_8);

        // Act
        int hash1 = HashUtil.hashFnv1a32(data);
        int hash2 = HashUtil.hash(data, HashUtil.FNV_HASH_INIT);

        // Assert
        assertEquals(hash1, hash2,
                "hashFnv1a32(bytes) should equal hash(bytes, FNV_HASH_INIT)");
    }

    // ========== Tests for hash(byte[], int) ==========

    /**
     * Tests hash with empty byte array and default init.
     */
    @Test
    public void testHash_ByteArray_EmptyArrayDefaultInit() {
        // Arrange
        byte[] emptyArray = new byte[0];

        // Act
        int hash = HashUtil.hash(emptyArray, HashUtil.FNV_HASH_INIT);

        // Assert
        assertEquals(HashUtil.FNV_HASH_INIT, hash,
                "Empty byte array with default init should return the initial value");
    }

    /**
     * Tests hash with empty byte array and custom init.
     */
    @Test
    public void testHash_ByteArray_EmptyArrayCustomInit() {
        // Arrange
        byte[] emptyArray = new byte[0];
        int customInit = 7777;

        // Act
        int hash = HashUtil.hash(emptyArray, customInit);

        // Assert
        assertEquals(customInit, hash,
                "Empty byte array with custom init should return the custom initial value");
    }

    /**
     * Tests hash with single byte and custom init.
     */
    @Test
    public void testHash_ByteArray_SingleByteCustomInit() {
        // Arrange
        byte[] data = new byte[]{0x42};
        int customInit = 100;

        // Act
        int hash = HashUtil.hash(data, customInit);

        // Assert
        int expected = (customInit ^ 0x42) * HashUtil.FNV_HASH_PRIME;
        assertEquals(expected, hash,
                "Hash should be computed using custom init value");
    }

    /**
     * Tests hash with multiple bytes and custom init.
     */
    @Test
    public void testHash_ByteArray_MultipleBytesCustomInit() {
        // Arrange
        byte[] data = "test".getBytes(StandardCharsets.UTF_8);
        int customInit = 12345;

        // Act
        int hash = HashUtil.hash(data, customInit);
        int hashDefault = HashUtil.hash(data, HashUtil.FNV_HASH_INIT);

        // Assert
        assertNotEquals(hashDefault, hash,
                "Hash with custom init should differ from hash with default init");
    }

    /**
     * Tests hash with same bytes but different init values.
     */
    @Test
    public void testHash_ByteArray_DifferentInitValues() {
        // Arrange
        byte[] data = new byte[]{1, 2, 3, 4};

        // Act
        int hash1 = HashUtil.hash(data, 1000);
        int hash2 = HashUtil.hash(data, 2000);

        // Assert
        assertNotEquals(hash1, hash2,
                "Same bytes with different init values should produce different hashes");
    }

    /**
     * Tests hash with zero init value.
     */
    @Test
    public void testHash_ByteArray_ZeroInit() {
        // Arrange
        byte[] data = new byte[]{5, 6, 7};

        // Act
        int hash = HashUtil.hash(data, 0);

        // Assert
        assertNotEquals(0, hash, "Hash with zero init and non-empty data should not be zero");
    }

    /**
     * Tests hash with negative init value.
     */
    @Test
    public void testHash_ByteArray_NegativeInit() {
        // Arrange
        byte[] data = new byte[]{1, 2, 3};
        int negativeInit = -500;

        // Act
        int hash = HashUtil.hash(data, negativeInit);

        // Assert
        assertNotEquals(negativeInit, hash, "Hash should be computed, not just return init value");
    }

    /**
     * Tests that hash(byte[], int) is deterministic.
     */
    @Test
    public void testHash_ByteArray_Deterministic() {
        // Arrange
        byte[] data = new byte[]{10, 20, 30};
        int init = 555;

        // Act
        int hash1 = HashUtil.hash(data, init);
        int hash2 = HashUtil.hash(data, init);

        // Assert
        assertEquals(hash1, hash2, "Same input and init should produce same hash");
    }

    /**
     * Tests hash computation through the entire method chain.
     * Verifies that all methods are consistent.
     */
    @Test
    public void testHash_MethodChainConsistency() {
        // Arrange
        String input = "consistency test";
        byte[] bytes = input.getBytes(StandardCharsets.UTF_8);

        // Act
        int hashString = HashUtil.hashFnv1a32_UTF8(input);
        int hashStringInit = HashUtil.hash(input, HashUtil.FNV_HASH_INIT);
        int hashBytes = HashUtil.hashFnv1a32(bytes);
        int hashBytesInit = HashUtil.hash(bytes, HashUtil.FNV_HASH_INIT);

        // Assert
        assertEquals(hashString, hashStringInit,
                "hashFnv1a32_UTF8 should equal hash(String, FNV_HASH_INIT)");
        assertEquals(hashBytes, hashBytesInit,
                "hashFnv1a32(bytes) should equal hash(bytes, FNV_HASH_INIT)");
        assertEquals(hashString, hashBytes,
                "String and byte array hashes should be equal");
    }

    /**
     * Tests with maximum int value as init.
     */
    @Test
    public void testHash_ByteArray_MaxIntInit() {
        // Arrange
        byte[] data = new byte[]{1};
        int maxInit = Integer.MAX_VALUE;

        // Act
        int hash = HashUtil.hash(data, maxInit);

        // Assert
        assertNotEquals(maxInit, hash, "Hash should be computed, not just return init value");
    }

    /**
     * Tests with minimum int value as init.
     */
    @Test
    public void testHash_ByteArray_MinIntInit() {
        // Arrange
        byte[] data = new byte[]{1};
        int minInit = Integer.MIN_VALUE;

        // Act
        int hash = HashUtil.hash(data, minInit);

        // Assert
        assertNotEquals(minInit, hash, "Hash should be computed, not just return init value");
    }

    /**
     * Tests hash with larger byte array.
     */
    @Test
    public void testHash_ByteArray_LargeArray() {
        // Arrange
        byte[] data = new byte[1000];
        for (int i = 0; i < data.length; i++) {
            data[i] = (byte) (i % 256);
        }

        // Act
        int hash = HashUtil.hash(data, HashUtil.FNV_HASH_INIT);

        // Assert
        assertNotEquals(HashUtil.FNV_HASH_INIT, hash,
                "Hash of large array should differ from initial value");
    }

    /**
     * Tests that modifying a byte array after hashing doesn't affect the hash result.
     */
    @Test
    public void testHash_ByteArray_ArrayModificationDoesNotAffectStoredHash() {
        // Arrange
        byte[] data = new byte[]{1, 2, 3};

        // Act
        int hashBefore = HashUtil.hash(data, HashUtil.FNV_HASH_INIT);
        data[0] = 99; // Modify array
        int hashAfterModification = HashUtil.hash(data, HashUtil.FNV_HASH_INIT);

        // Assert
        assertNotEquals(hashBefore, hashAfterModification,
                "Hash should change when input array is modified");
    }

    /**
     * Tests FNV constants are correctly defined.
     */
    @Test
    public void testFNV_Constants() {
        // Assert
        assertEquals(0x811c9dc5, HashUtil.FNV_HASH_INIT,
                "FNV_HASH_INIT should be 0x811c9dc5");
        assertEquals(0x01000193, HashUtil.FNV_HASH_PRIME,
                "FNV_HASH_PRIME should be 0x01000193");
    }

    /**
     * Tests manual FNV-1a computation matches the implementation.
     */
    @Test
    public void testHash_ManualFNV1aComputation() {
        // Arrange
        byte[] data = new byte[]{0x61, 0x62, 0x63}; // "abc"

        // Act - Manual computation
        int hash = HashUtil.FNV_HASH_INIT;
        for (byte b : data) {
            hash ^= b;
            hash *= HashUtil.FNV_HASH_PRIME;
        }

        // Assert
        int computedHash = HashUtil.hashFnv1a32(data);
        assertEquals(hash, computedHash,
                "Manual FNV-1a computation should match implementation");
    }
}
