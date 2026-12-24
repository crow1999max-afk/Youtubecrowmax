package com.crowmax.youtubecrowmax.data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.jsoup.Jsoup

object DownloadManager {
    suspend fun extractVideoInfo(url: String): VideoInfo = withContext(Dispatchers.IO) {
        val videoId = extractVideoId(url)
        val doc = Jsoup.connect("https://www.youtube.com/watch?v=$videoId")
            .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36")
            .timeout(15000)
            .get()

        val title = doc.select("meta[name=title]").attr("content")
            .ifEmpty { "فيديو يوتيوب" }
        val channel = doc.select("link[itemprop=name]").attr("content")
            .ifEmpty { "قناة غير معروفة" }
        val duration = doc.select("meta[itemprop=duration]").attr("content")
            .ifEmpty { "غير معروف" }
            .let { raw ->
                if (raw.startsWith("PT")) {
                    raw.removePrefix("PT").lowercase()
                        .replace("h", " ساعة ")
                        .replace("m", " دقيقة ")
                        .replace("s", " ثانية")
                        .trim()
                } else raw
            }

        VideoInfo(videoId, title, channel, duration, url)
    }

    suspend fun downloadVideo(info: VideoInfo, onProgress: (Float) -> Unit) = withContext(Dispatchers.IO) {
        for (i in 1..10) {
            onProgress(i / 10f)
            kotlinx.coroutines.delay(200)
        }
        DownloadHistory.add(info)
    }

    private fun extractVideoId(url: String): String {
        val patterns = listOf(
            Regex("""v=([a-zA-Z0-9_-]{11})"""),
            Regex("""youtu\.be/([a-zA-Z0-9_-]{11})"""),
            Regex("""embed/([a-zA-Z0-9_-]{11})""")
        )
        for (p in patterns) {
            p.find(url)?.groupValues?.get(1)?.let { return it }
        }
        throw IllegalArgumentException("رابط يوتيوب غير صالح")
    }
}