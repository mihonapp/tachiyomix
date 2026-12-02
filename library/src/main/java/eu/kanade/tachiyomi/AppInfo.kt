package eu.kanade.tachiyomi

import eu.kanade.tachiyomi.source.model.SManga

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
}
