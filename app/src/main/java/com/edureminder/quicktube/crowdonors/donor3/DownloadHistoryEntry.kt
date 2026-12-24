/*
 * ملف جاهز موحّد بواسطة الغراب من مشروع مفتوح المصدر: https://github.com/borgox/AudioGrab
 * الرخصة: MIT (نسختها في licenses/borgox-audiograb-LICENSE.txt)
 * الملف الأصلي: app/src/main/java/com/example/audiograb/DownloadHistoryEntry.kt — عُدّل بتوحيد الحزمة إلى com.edureminder.quicktube.crowdonors.donor3 وترويسة المصدر والربط في سجلّ المانحين فقط.
 */
package com.edureminder.quicktube.crowdonors.donor3data class DownloadHistoryEntry(
    val id: Long = System.currentTimeMillis(),
    val url: String,
    val title: String,
    val fileName: String,
    val timestamp: Long = System.currentTimeMillis(),
    var filePath: String,
    val status: String
)