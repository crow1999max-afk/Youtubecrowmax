# YouTube CrowMax ProGuard Rules
-keepattributes *Annotation*
-keep class com.crowmax.youtubecrowmax.** { *; }
-dontwarn okhttp3.**
-dontwarn org.jsoup.**