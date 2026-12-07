package me.nathan.dsusideloader.util

import org.junit.Assert.assertEquals
import org.junit.Test

class FilenameUtilsTest {

    @Test
    fun appendToDigitsToString_extractsDigitsAndAppendsSuffix() {
        assertEquals("16GB", FilenameUtils.appendToDigitsToString("16", "GB"))
        assertEquals("16GB", FilenameUtils.appendToDigitsToString("16GB", "GB"))
        assertEquals("128GB", FilenameUtils.appendToDigitsToString("a1b2c8", "GB"))
    }

    @Test
    fun appendToDigitsToString_returnsEmptyWhenNoDigitsPresent() {
        assertEquals("", FilenameUtils.appendToDigitsToString("", "GB"))
        assertEquals("", FilenameUtils.appendToDigitsToString("GB", "GB"))
        assertEquals("", FilenameUtils.appendToDigitsToString("abc", "GB"))
    }

    @Test
    fun getDigits_returnsOnlyDigits() {
        assertEquals("2048", FilenameUtils.getDigits("2048MB"))
        assertEquals("", FilenameUtils.getDigits("no-digits"))
    }

    @Test
    fun parseDocumentPath_handlesPrimaryStorage() {
        val raw = "/tree/primary:Download/document/primary:Download/system.img.gz"
        assertEquals(
            "file:///storage/emulated/0/Download/system.img.gz",
            FilenameUtils.parseDocumentPath(raw, false),
        )
        assertEquals(
            "'file:///storage/emulated/0/Download/system.img.gz'",
            FilenameUtils.parseDocumentPath(raw, true),
        )
    }

    @Test
    fun parseDocumentPath_quotesEmulatedStoragePathProperly() {
        val raw = "/document/raw:/storage/emulated/0/Download/system.img.gz"
        assertEquals(
            "file:///storage/emulated/0/Download/system.img.gz",
            FilenameUtils.parseDocumentPath(raw, false),
        )
        assertEquals(
            "'file:///storage/emulated/0/Download/system.img.gz'",
            FilenameUtils.parseDocumentPath(raw, true),
        )
    }

    @Test
    fun parseDocumentPath_handlesExternalVolume() {
        val raw = "/tree/1234-5678:dsu/document/1234-5678:dsu/system.img.gz"
        assertEquals(
            "file:///storage/1234-5678/dsu/system.img.gz",
            FilenameUtils.parseDocumentPath(raw, false),
        )
        assertEquals(
            "'file:///storage/1234-5678/dsu/system.img.gz'",
            FilenameUtils.parseDocumentPath(raw, true),
        )
    }

    @Test
    fun parseDocumentPath_handlesMalformedPathWithoutThrowing() {
        assertEquals(
            "file:///some/plain/path.img",
            FilenameUtils.parseDocumentPath("/some/plain/path.img", false),
        )
        assertEquals(
            "'file:///some/plain/path.img'",
            FilenameUtils.parseDocumentPath("/some/plain/path.img", true),
        )
    }
}
