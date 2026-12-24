package com.crowmax.youtubecrowmax.data

object DownloadHistory {
    private val history = mutableListOf<VideoInfo>()

    fun add(info: VideoInfo) {
        history.removeAll { it.videoId == info.videoId }
        history.add(0, info)
    }

    fun getHistory(): List<VideoInfo> = history.toList()

    fun clear() = history.clear()
}