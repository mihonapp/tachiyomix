package eu.kanade.tachiyomi.source.model

import android.net.Uri

@Suppress("Unused")
class Page(
    /**
     * Position of the page in the chapter, starting at `0`.
     */
    val index: Int,
    /**
     * URL of the page, for sources that get [imageUrl] from it in
     * [getImageUrl][eu.kanade.tachiyomi.source.online.HttpSource.getImageUrl]. Empty if not used.
     */
    val url: String = "",
    /**
     * URL of the page image. `null` to get it from [url] with
     * [getImageUrl][eu.kanade.tachiyomi.source.online.HttpSource.getImageUrl].
     */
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
    /**
     * Location of the page image on the device.
     */
    @Deprecated("Not used by sources")
    var uri: Uri? = null

    @Suppress("DEPRECATION")
    @Deprecated("Use the constructor without uri", ReplaceWith("Page(index, url, imageUrl)"))
    constructor(index: Int, url: String, imageUrl: String?, uri: Uri?) : this(index, url, imageUrl) {
        this.uri = uri
    }
}
