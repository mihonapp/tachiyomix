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
     * Highest [SManga.SexualContent] tier the user allows in the app's content warning preference.
     *
     * Sources may use it to leave out entries above this tier from popular, latest and search results,
     * e.g. `mangas.filter { it.sexualContent <= AppInfo.getMaxSexualContent() }`.
     *
     * @since tachiyomix 1.7
     */
    fun getMaxSexualContent(): SManga.SexualContent = throw Exception("Stub!")
}
