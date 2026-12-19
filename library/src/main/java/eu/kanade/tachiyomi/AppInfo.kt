package eu.kanade.tachiyomi

import eu.kanade.tachiyomi.source.model.SManga
import kotlin.time.Instant

@Suppress("Unused")
object AppInfo {
    /**
     * Version code of the host application. May be useful for sharing as User-Agent information.
     * Note that this value differs between forks so logic should not rely on it.
     *
     * @since extension-lib 1.3
     */
    fun getVersionCode(): Int = throw Exception("Stub!")

    /**
     * Version name of the host application. May be useful for sharing as User-Agent information.
     * Note that this value differs between forks so logic should not rely on it.
     *
     * @since extension-lib 1.3
     */
    fun getVersionName(): String = throw Exception("Stub!")

    /**
     * Highest [SManga.ContentRating] the user allows in the app.
     *
     * Sources whose site filters by content rating may pass it along with popular, latest and search requests.
     * It's read when a request is made, so results already loaded don't change with it.
     *
     * @since tachiyomix 1.7
     */
    fun getMaxContentRating(): SManga.ContentRating = throw Exception("Stub!")

    /**
     * End of the user's last visit to the app's WebView for the source with [sourceId], that is, the time they closed
     * it, or `null` if they haven't opened it during this run of the app.
     *
     * A source that reads login state from the WebView (cookies or local storage) may store this along with what it
     * read, and only read it again once this time changes, instead of on every request. The time is of the visit's
     * end, so whatever the user did in the WebView, such as logging in, is done by then.
     *
     * Visits aren't remembered across restarts of the app, so a source that keeps what it read in storage still has to
     * read it again the first time it's asked after a restart.
     *
     * @since tachiyomix 1.7
     */
    fun getLastWebViewVisit(sourceId: Long): Instant? = throw Exception("Stub!")
}
