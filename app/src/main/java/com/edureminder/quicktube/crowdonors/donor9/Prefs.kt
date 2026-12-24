/*
 * ملف جاهز موحّد بواسطة الغراب من مشروع مفتوح المصدر: https://github.com/LamriRaid/Major-Downloader-Android
 * الرخصة: MIT (نسختها في licenses/lamriraid-major-downloader-android-LICENSE.txt)
 * الملف الأصلي: app/src/main/java/com/rb/majordownloader/Prefs.kt — عُدّل بتوحيد الحزمة إلى com.edureminder.quicktube.crowdonors.donor9 وترويسة المصدر والربط في سجلّ المانحين فقط.
 */
package com.edureminder.quicktube.crowdonors.donor9import android.content.Context

/** Simple persistent settings. */
class Prefs(context: Context) {
    private val sp = context.applicationContext.getSharedPreferences("settings", Context.MODE_PRIVATE)

    var mode: String
        get() = sp.getString("mode", MODE_VIDEO) ?: MODE_VIDEO
        set(v) = sp.edit().putString("mode", v).apply()

    var quality: String
        get() = sp.getString("quality", QUALITIES.first()) ?: QUALITIES.first()
        set(v) = sp.edit().putString("quality", v).apply()

    var container: String
        get() = sp.getString("container", "mp4") ?: "mp4"
        set(v) = sp.edit().putString("container", v).apply()

    var compat: Boolean
        get() = sp.getBoolean("compat", false)
        set(v) = sp.edit().putBoolean("compat", v).apply()

    var playlist: Boolean
        get() = sp.getBoolean("playlist", false)
        set(v) = sp.edit().putBoolean("playlist", v).apply()

    var wifiOnly: Boolean
        get() = sp.getBoolean("wifiOnly", false)
        set(v) = sp.edit().putBoolean("wifiOnly", v).apply()

    var autoUpdate: Boolean
        get() = sp.getBoolean("autoUpdate", true)
        set(v) = sp.edit().putBoolean("autoUpdate", v).apply()

    var lastUpdateCheck: Long
        get() = sp.getLong("lastUpdateCheck", 0L)
        set(v) = sp.edit().putLong("lastUpdateCheck", v).apply()

    /** Folder picked with the system folder picker, or null for Downloads/Major Downloader. */
    var treeUri: String?
        get() = sp.getString("treeUri", null)
        set(v) = sp.edit().putString("treeUri", v).apply()

    fun options() = Engine.Options(
        mode = mode,
        quality = quality,
        container = container,
        compat = compat,
        playlist = playlist,
    )

    companion object {
        const val MODE_VIDEO = "video"
        const val MODE_MP3 = "mp3"
        val QUALITIES = listOf("Best available", "4K (2160p)", "1440p", "1080p", "720p", "480p")
        val CONTAINERS = listOf("mp4", "mkv", "webm")

        fun heightFor(quality: String): Int? = when (quality) {
            "4K (2160p)" -> 2160
            "1440p" -> 1440
            "1080p" -> 1080
            "720p" -> 720
            "480p" -> 480
            else -> null
        }
    }
}
