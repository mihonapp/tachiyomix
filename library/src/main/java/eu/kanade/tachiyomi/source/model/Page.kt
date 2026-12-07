package eu.kanade.tachiyomi.source.model

import android.net.Uri

@Suppress("Unused")
class Page(
    val index: Int,
    val url: String = "",
    var imageUrl: String? = null,
    /**
     * URL of the music playing while this page is shown, requested like page images.
     *
     * Consecutive pages with the same URL are one track. `null` for no music.
     *
     * @see SChapter.hasMusic
     * @since tachiyomix 1.7
     */
    var musicUrl: String? = null,
) {
    @Deprecated("Not used by sources")
    var uri: Uri? = null

    @Suppress("DEPRECATION")
    @Deprecated("Use the constructor without uri", ReplaceWith("Page(index, url, imageUrl)"))
    constructor(index: Int, url: String, imageUrl: String?, uri: Uri?) : this(index, url, imageUrl) {
        this.uri = uri
    }
}
