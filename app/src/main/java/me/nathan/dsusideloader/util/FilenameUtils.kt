package me.nathan.dsusideloader.util

import android.content.ContentResolver
import android.content.Context
import android.database.Cursor
import android.net.Uri
import android.provider.OpenableColumns
import androidx.documentfile.provider.DocumentFile

class FilenameUtils {

    companion object {

        /**
         * Append text to the end of all digits containing in a string
         * @param input String containing digits
         * @param textToAppend Text that will be appended
         * @return Formatted string, if there is no digits in "input", a empty string will be returned.
         */
        fun appendToDigitsToString(input: String, textToAppend: String): String {
            var newText = input.filter { it.isDigit() } + textToAppend
            if (newText == textToAppend) {
                newText = ""
            }
            return newText
        }

        /**
         * Tries to convert DocumentFile uri to real path
         * isn't guaranteed that will work with all kinds of path
         */
        fun getFilePath(uri: Uri, addQuotes: Boolean = false): String {
            return parseDocumentPath(uri.path.toString(), addQuotes)
        }

        internal fun parseDocumentPath(rawPath: String, addQuotes: Boolean = false): String {
            val safStorage = rawPath.substringAfter("/document/", "").replace("/tree/", "")
            if (safStorage.isEmpty() || !safStorage.contains(":")) {
                val fallback = if (rawPath.startsWith("file://")) rawPath else "file://$rawPath"
                return if (addQuotes) "'$fallback'" else fallback
            }
            val path = safStorage.substringAfter(":")
            val finalPath = when {
                path.contains("/storage/emulated") -> "file://$path"
                safStorage.contains("primary") -> "file:///storage/emulated/0/$path"
                else -> "file:///storage/${safStorage.replace(":", "/")}"
            }
            return if (addQuotes) "'$finalPath'" else finalPath
        }

        fun queryName(resolver: ContentResolver, uri: Uri): String {
            resolver.query(uri, null, null, null, null)?.use { returnCursor: Cursor ->
                val nameIndex: Int = returnCursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                if (nameIndex >= 0 && returnCursor.moveToFirst()) {
                    return returnCursor.getString(nameIndex) ?: ""
                }
            }
            return ""
        }

        fun getDigits(input: String): String {
            return appendToDigitsToString(input, "")
        }

        fun getLengthFromFile(context: Context, uri: Uri): Long {
            return DocumentFile.fromSingleUri(context, uri)!!.length()
        }
    }
}
