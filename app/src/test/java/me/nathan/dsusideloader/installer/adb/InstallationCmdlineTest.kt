package me.nathan.dsusideloader.installer.adb

import me.nathan.dsusideloader.model.DSUConstants
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class InstallationCmdlineTest {

    @Test
    fun getCmd_includesSystemSizeWhenProvided() {
        val userdataSize = 8L * 1024 * 1024 * 1024
        val imageSize = 3L * 1024 * 1024 * 1024
        val cmd = InstallationCmdline(
            Triple(userdataSize, "'file:///storage/emulated/0/dsu/system.img.gz'", imageSize),
        ).getCmd()

        assertEquals(
            "am start-activity " +
                "-n com.android.dynsystem/com.android.dynsystem.VerificationActivity " +
                "-a android.os.image.action.START_INSTALL " +
                "-d 'file:///storage/emulated/0/dsu/system.img.gz' " +
                "--el KEY_USERDATA_SIZE $userdataSize " +
                "--el KEY_SYSTEM_SIZE $imageSize",
            cmd,
        )
    }

    @Test
    fun getCmd_omitsSystemSizeWhenDefault() {
        val userdataSize = DSUConstants.DEFAULT_USERDATA
        val cmd = InstallationCmdline(
            Triple(
                userdataSize,
                "'file:///storage/emulated/0/dsu/dsu.zip'",
                DSUConstants.DEFAULT_IMAGE_SIZE,
            ),
        ).getCmd()

        assertTrue(cmd.contains("--el KEY_USERDATA_SIZE $userdataSize"))
        assertFalse(cmd.contains("KEY_SYSTEM_SIZE"))
    }
}
