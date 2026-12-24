package com.edureminder.quicktube

/** سجلّ مانحي الغراب: ملفات جاهزة من مشاريع مرخّصة موحّدة داخل التطبيق. */
object CrowDonorRegistry {
    val donorTypes: List<Class<*>> = listOf(
        com.edureminder.quicktube.crowdonors.donor1.ReadCookies::class.java,
        com.edureminder.quicktube.crowdonors.donor1.HostCookie::class.java,
        com.edureminder.quicktube.crowdonors.donor2.BatchAudioFormats::class.java,
        com.edureminder.quicktube.crowdonors.donor3.DownloadHistoryEntry::class.java,
        com.edureminder.quicktube.crowdonors.donor4.FitSpec::class.java,
        com.edureminder.quicktube.crowdonors.donor4.ConvertSpec::class.java,
        com.edureminder.quicktube.crowdonors.donor4.FitTooLargeException::class.java,
        com.edureminder.quicktube.crowdonors.donor4.EncodeException::class.java,
        com.edureminder.quicktube.crowdonors.donor4.VideoFitter::class.java,
        com.edureminder.quicktube.crowdonors.donor5.CookieStore::class.java,
        com.edureminder.quicktube.crowdonors.donor5.Auth::class.java,
        com.edureminder.quicktube.crowdonors.donor6.LivePhotoFormat::class.java,
        com.edureminder.quicktube.crowdonors.donor7.NativePlayer::class.java,
        com.edureminder.quicktube.crowdonors.donor8.TrimCancelledException::class.java,
        com.edureminder.quicktube.crowdonors.donor8.VideoTrimmer::class.java,
        com.edureminder.quicktube.crowdonors.donor8.Request::class.java,
        com.edureminder.quicktube.crowdonors.donor8.Result::class.java,
        com.edureminder.quicktube.crowdonors.donor9.Prefs::class.java,
        com.edureminder.quicktube.crowdonors.donor10.CommandTemplate::class.java,
        com.edureminder.quicktube.crowdonors.donor10.OptionShortcut::class.java,
        com.edureminder.quicktube.crowdonors.donor10.CookieProfile::class.java,
        com.edureminder.quicktube.crowdonors.donor10.DownloadedVideoInfo::class.java,
        com.edureminder.quicktube.crowdonors.donor10.OwlDatabaseHelper::class.java)
    val donorSources: List<String> = listOf(
        "Kaos599/Maglev (GPL-3.0) — modules/maglev-engine/android/src/main/java/com/maglev/engine/videosites/ReadCookies.kt ← app/src/main/java/com/edureminder/quicktube/crowdonors/donor1/ReadCookies.kt",
        "SibtainOcn/Hazel (GPL-3.0) — app/src/main/java/com/hazel/android/download/BatchAudioFormats.kt ← app/src/main/java/com/edureminder/quicktube/crowdonors/donor2/BatchAudioFormats.kt",
        "borgox/AudioGrab (MIT) — app/src/main/java/com/example/audiograb/DownloadHistoryEntry.kt ← app/src/main/java/com/edureminder/quicktube/crowdonors/donor3/DownloadHistoryEntry.kt",
        "snehangshu2002/magpie (MIT) — android/app/src/main/kotlin/com/snehangshu/magpie/engine/VideoFitter.kt ← app/src/main/java/com/edureminder/quicktube/crowdonors/donor4/VideoFitter.kt",
        "zachisparanoid/grabreel (MIT) — app/src/main/java/io/github/zachisparanoid/grabreel/CookieStore.kt ← app/src/main/java/com/edureminder/quicktube/crowdonors/donor5/CookieStore.kt",
        "liuyouwu1999/linkdown (GPL-3.0) — app/src/main/java/top/linkdown/android/engine/internal/LivePhotoFormat.kt ← app/src/main/java/com/edureminder/quicktube/crowdonors/donor6/LivePhotoFormat.kt",
        "RX580xsk/YutaDL (GPL-3.0) — app/src/main/java/com/videodl/app/NativePlayer.kt ← app/src/main/java/com/edureminder/quicktube/crowdonors/donor7/NativePlayer.kt",
        "vannt-dev/nimbleclip (MIT) — android/app/src/main/kotlin/com/vannt/nimbleclip/VideoTrimmer.kt ← app/src/main/java/com/edureminder/quicktube/crowdonors/donor8/VideoTrimmer.kt",
        "LamriRaid/Major-Downloader-Android (MIT) — app/src/main/java/com/rb/majordownloader/Prefs.kt ← app/src/main/java/com/edureminder/quicktube/crowdonors/donor9/Prefs.kt",
        "skyriman99-hub/owl (MIT) — owl-android/app/src/main/java/com/owl/downloader/database/OwlDatabase.kt ← app/src/main/java/com/edureminder/quicktube/crowdonors/donor10/OwlDatabase.kt")
}
