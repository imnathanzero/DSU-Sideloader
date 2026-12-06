package me.nathan.dsusideloader.installer.root

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class DSUInstallerTest {

    @Test
    fun shouldInstallEntry_acceptsSupportedImgEntries() {
        assertTrue(DSUInstaller.shouldInstallEntry("system.img"))
        assertTrue(DSUInstaller.shouldInstallEntry("product.img"))
        assertTrue(DSUInstaller.shouldInstallEntry("system_ext.img"))
        assertTrue(DSUInstaller.shouldInstallEntry("vendor.img"))
        assertTrue(DSUInstaller.shouldInstallEntry("images/system.img"))
    }

    @Test
    fun shouldInstallEntry_rejectsUnsupportedPartitions() {
        assertFalse(DSUInstaller.shouldInstallEntry("vbmeta.img"))
        assertFalse(DSUInstaller.shouldInstallEntry("boot.img"))
        assertFalse(DSUInstaller.shouldInstallEntry("userdata.img"))
        assertFalse(DSUInstaller.shouldInstallEntry("dtbo.img"))
        assertFalse(DSUInstaller.shouldInstallEntry("super_empty.img"))
        assertFalse(DSUInstaller.shouldInstallEntry("system_other.img"))
        assertFalse(DSUInstaller.shouldInstallEntry("scratch.img"))
        assertFalse(DSUInstaller.shouldInstallEntry("images/vbmeta.img"))
    }

    @Test
    fun shouldInstallEntry_rejectsNonImgEntries() {
        assertFalse(DSUInstaller.shouldInstallEntry("README.txt"))
        assertFalse(DSUInstaller.shouldInstallEntry("system.img.gz"))
        assertFalse(DSUInstaller.shouldInstallEntry("system"))
        assertFalse(DSUInstaller.shouldInstallEntry(""))
    }

    @Test
    fun isPartitionSupported_checksBlocklist() {
        assertTrue(DSUInstaller.isPartitionSupported("system"))
        assertFalse(DSUInstaller.isPartitionSupported("boot"))
        assertFalse(DSUInstaller.isPartitionSupported("userdata"))
    }

    @Test
    fun extractPartitionName_stripsDirectoryAndExtension() {
        assertEquals("system", DSUInstaller.extractPartitionName("system.img"))
        assertEquals("system", DSUInstaller.extractPartitionName("images/system.img"))
        assertEquals("system_ext", DSUInstaller.extractPartitionName("a/b/system_ext.img"))
    }
}
