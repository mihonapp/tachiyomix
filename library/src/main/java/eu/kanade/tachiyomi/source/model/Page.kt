package eu.kanade.tachiyomi.source.model

import android.net.Uri

@Suppress("Unused")
class Page(
    val index: Int,
    val url: String = "",
    var imageUrl: String? = null,
    var backgroundMusicUrl: String? = null,
) {
    var uri: Uri? = null

    @Deprecated("Use the constructor without uri", ReplaceWith("Page(index, url, imageUrl)"))
    constructor(index: Int, url: String, imageUrl: String?, uri: Uri?) : this(index, url, imageUrl) {
        this.uri = uri
    }
}
