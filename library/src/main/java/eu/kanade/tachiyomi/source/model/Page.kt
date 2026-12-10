package eu.kanade.tachiyomi.source.model

import android.net.Uri

@Suppress("Unused")
class Page(
    val url: String = "",
    var imageUrl: String? = null,
    /**
     * Key of the music playing while this page is shown, turned into a request with
     * [musicRequest][eu.kanade.tachiyomi.source.online.HttpSource.musicRequest] right before it's played or
     * downloaded. It must stay valid as long as the page list is cached, so it can't be a url that expires.
     *
     * Consecutive pages with the same key are one track; a different key starts a new one. `null` for no
     * music, which stops the track playing when the page is shown.
     *
     * @see SChapter.hasMusic
     * @since tachiyomix 1.7
     */
    var musicKey: String? = null,
) {
    @Deprecated("Not used by the app")
    val index: Int = throw Exception("Stub!")

    @Deprecated("Not used by sources")
    var uri: Uri? = null

    @Suppress("DEPRECATION")
    @Deprecated("The app doesn't utilize the index and uri fields", ReplaceWith("Page(url, imageUrl)"))
    constructor(
        index: Int,
        url: String = "",
        imageUrl: String? = null,
        uri: Uri? = null,
    ) : this(url, imageUrl) {
        this.uri = uri
    }
}
