package me.nathan.dsusideloader.util

import org.junit.Assert.assertEquals
import org.junit.Test

class CmdRunnerTest {

    @Test
    fun resolveShellBinary_prefersAndroidShellWhenPresent() {
        assertEquals("/system/bin/sh", CmdRunner.resolveShellBinary(androidShellExists = true))
        assertEquals("/bin/sh", CmdRunner.resolveShellBinary(androidShellExists = false))
    }
}
