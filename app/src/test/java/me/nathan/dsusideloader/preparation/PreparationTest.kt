package me.nathan.dsusideloader.preparation

import java.io.ByteArrayInputStream
import java.io.InputStream
import org.junit.Assert.assertEquals
import org.junit.Test

class PreparationTest {

    @Test
    fun readGzipIsize_readsUnsignedLittleEndianTrailer() {
        // 0x90000000 = 2,415,919,104 bytes (> Int.MAX_VALUE)
        val payload = ByteArray(16)
        payload[12] = 0x00
        payload[13] = 0x00
        payload[14] = 0x00
        payload[15] = 0x90.toByte()

        val size = Preparation.readGzipIsize(ByteArrayInputStream(payload), payload.size.toLong())
        assertEquals(0x90000000L, size)
    }

    @Test
    fun readGzipIsize_handlesPartialSkipAndRead() {
        val payload = ByteArray(20)
        // Little-endian 0x04030201 = 67,305,985
        payload[16] = 0x01
        payload[17] = 0x02
        payload[18] = 0x03
        payload[19] = 0x04

        val trickleStream = object : InputStream() {
            private val delegate = ByteArrayInputStream(payload)

            override fun read(): Int = delegate.read()

            override fun read(b: ByteArray, off: Int, len: Int): Int {
                return delegate.read(b, off, minOf(len, 1))
            }

            override fun skip(n: Long): Long {
                return delegate.skip(minOf(n, 3L))
            }
        }

        val size = Preparation.readGzipIsize(trickleStream, payload.size.toLong())
        assertEquals(0x04030201L, size)
    }

    @Test
    fun readGzipIsize_returnsNegativeOneWhenTooShortOrTruncated() {
        assertEquals(-1L, Preparation.readGzipIsize(ByteArrayInputStream(ByteArray(3)), 3L))
        assertEquals(-1L, Preparation.readGzipIsize(ByteArrayInputStream(ByteArray(5)), 10L))
    }
}
