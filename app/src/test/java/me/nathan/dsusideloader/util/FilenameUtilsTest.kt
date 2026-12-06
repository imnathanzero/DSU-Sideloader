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
}
