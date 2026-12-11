package com.omgodse.notally.miscellaneous

import android.app.Application
import com.omgodse.notally.preferences.Preferences
import com.omgodse.notally.room.NotallyDatabase
import java.io.File
import java.io.FileInputStream
import java.util.zip.ZipEntry
import java.util.zip.ZipOutputStream

object Export {

    const val PreferencesEntryName = "Preferences"

    fun backupDatabase(app: Application, zipStream: ZipOutputStream) {
        val entry = ZipEntry(NotallyDatabase.DatabaseName)
        zipStream.putNextEntry(entry)

        val file = app.getDatabasePath(NotallyDatabase.DatabaseName)
        val inputStream = FileInputStream(file)
        inputStream.copyTo(zipStream)
        inputStream.close()

        zipStream.closeEntry()
    }

    fun backupPreferences(app: Application, zipStream: ZipOutputStream) {
        val entry = ZipEntry(PreferencesEntryName)
        zipStream.putNextEntry(entry)
        zipStream.write(Preferences.getInstance(app).toBackupJson().toString().toByteArray(Charsets.UTF_8))
        zipStream.closeEntry()
    }

    fun backupFile(zipStream: ZipOutputStream, root: File?, folder: String, name: String) {
        val file = if (root != null) File(root, name) else null
        if (file != null && file.exists()) {
            val entry = ZipEntry("$folder/$name")
            zipStream.putNextEntry(entry)

            val inputStream = FileInputStream(file)
            inputStream.copyTo(zipStream)
            inputStream.close()

            zipStream.closeEntry()
        }
    }
}