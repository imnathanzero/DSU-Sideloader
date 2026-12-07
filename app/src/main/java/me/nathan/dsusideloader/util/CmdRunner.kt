package me.nathan.dsusideloader.util

import com.topjohnwu.superuser.CallbackList
import com.topjohnwu.superuser.Shell
import java.io.BufferedReader
import java.io.File
import java.io.IOException
import java.io.InputStreamReader

object CmdRunner {

    var process: Process? = null

    internal fun resolveShellBinary(androidShellExists: Boolean = File("/system/bin/sh").exists()): String {
        return if (androidShellExists) "/system/bin/sh" else "/bin/sh"
    }

    fun run(cmd: String): String {
        return if (Shell.getShell().isRoot) {
            Shell.cmd(cmd).exec().out.toString()
        } else {
            runCommand(cmd)
        }
    }

    fun runReadEachLine(cmd: String, onReceive: (String) -> Unit) {
        if (Shell.getShell().isRoot) {
            val callbackList: CallbackList<String> = object : CallbackList<String>() {
                override fun onAddElement(s: String) {
                    onReceive(s)
                }
            }
            Shell.cmd(cmd).to(callbackList).submit()
        } else {
            runCommand(cmd, onReceive)
        }
    }

    private fun runCommand(cmd: String, onReceive: (String) -> Unit) {
        val proc = ProcessBuilder(resolveShellBinary(), "-c", cmd).start()
        process = proc
        try {
            BufferedReader(InputStreamReader(proc.inputStream)).use { bufferedReader ->
                var line: String?
                while (bufferedReader.readLine().also { line = it } != null) {
                    if (!line.isNullOrEmpty()) onReceive(line!!)
                }
            }
        } catch (_: IOException) {
        }
    }

    private fun runCommand(cmd: String): String {
        val output = StringBuilder()
        runCommand(cmd) {
            output.append(it).append('\n')
        }
        return output.toString()
    }

    fun destroy() {
        if (Shell.getShell().isRoot) {
            Shell.getShell().close()
            Shell.getShell()
            return
        }
        if (process != null) {
            process!!.destroy()
            process = null
        }
    }
}
