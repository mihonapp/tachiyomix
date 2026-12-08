package eu.kanade.tachiyomi.source

import eu.kanade.tachiyomi.source.filter.Filter
import eu.kanade.tachiyomi.source.filter.FilterValues
import eu.kanade.tachiyomi.source.model.FilterList
import eu.kanade.tachiyomi.source.model.MangasPage
import eu.kanade.tachiyomi.source.model.Page
import eu.kanade.tachiyomi.source.model.SChapter
import eu.kanade.tachiyomi.source.model.SManga
import eu.kanade.tachiyomi.source.model.SMangaUpdate

/**
 * A basic interface for creating a source. It could be an online source, a local source, etc...
 */
@Suppress("Unused")
interface Source {

    /**
     * ID for the source. Must be unique.
     */
    val id: Long

    /**
     * Name of the source.
     */
    val name: String

    /**
     * Primary language of the source.
     *
     * Expected to be a valid IETF BCP 47 language tag, for example:
     * * `"en"` → English
     * * `"en-US"` → English (United States)
     * * `"zh-Hant"` → Traditional Chinese
     * * `"es-419"` → Spanish (Latin America)
     * * `"mul"` → Multiple languages
     * * `"und"` → Undetermined
     *
     * Sources containing multiple languages should use the language tag `"mul"`.
     * Sources with language-independent content or content without readable text
     * should use the language tag `"und"`.
     *
     * For backward compatibility, the default [CatalogueSource] implementation
     * normalizes the legacy values `"all"` and `"other"` returned by
     * [CatalogueSource.lang] to `"mul"` and `"und"`, respectively.
     *
     * @see SManga.language
     * @see SChapter.language
     * @since tachiyomix 1.7
     */
    val language: String

    /**
     * Whether the source has support for latest updates.
     */
    val supportsLatest: Boolean

    /**
     * Returns the list of filters for the source.
     */
    @Deprecated("Use the filter API instead", ReplaceWith("getFilters"))
    fun getFilterList(): FilterList = throw Exception("Stub!")

    /**
     * Returns the filters the source accepts for [getSearchManga].
     *
     * May do I/O, for example to fetch a list of genres. The source caches what it fetched: this
     * may be called often and concurrently, and should return without I/O once the data is there.
     * The list may differ between calls (after a login, a preference change, a fetch), but an id
     * keeps its meaning.
     *
     * [getSearchManga] does not depend on this having been called.
     *
     * @since tachiyomix 1.7
     * @return the filters in display order, empty if there are none. Ids are unique within the
     * list, [Filter.Section] members included.
     * @throws Exception if the filters could not be loaded. A later call tries again.
     */
    suspend fun getFilters(): List<Filter> = throw Exception("Stub!")

    /**
     * Get a page with a list of manga.
     *
     * @since tachiyomix 1.6
     * @param page the page number to retrieve.
     */
    suspend fun getPopularManga(page: Int): MangasPage

    /**
     * Get a page with a list of latest manga updates.
     *
     * @since tachiyomix 1.6
     * @param page the page number to retrieve.
     */
    suspend fun getLatestUpdates(page: Int): MangasPage

    /**
     * Get a page with a list of manga.
     *
     * @since tachiyomix 1.7
     * @param page the page number to retrieve.
     * @param query the search query, empty if there is none.
     * @param filters values for the filters of [getFilters]. A filter without a value has its
     * default.
     */
    suspend fun getSearchManga(page: Int, query: String, filters: FilterValues): MangasPage = throw Exception("Stub!")

    /**
     * Get a page with a list of manga.
     *
     * @since tachiyomix 1.6
     * @param page the page number to retrieve.
     * @param query the search query.
     * @param filters the list of filters to apply.
     */
    @Deprecated("Use the filter API instead", ReplaceWith("getSearchManga"))
    suspend fun getSearchManga(page: Int, query: String, filters: FilterList): MangasPage = throw Exception("Stub!")

    /**
     * Fetches updated information for a manga.
     *
     * Depending on the provided flags or source availability, this may include
     * updated manga metadata, available chapters, or both.
     *
     * If a value is not requested, the existing provided value can be returned as-is.
     * The host app may apply any returned updates regardless of the flags,
     * so care should be taken to only return accurate and intentional changes.
     *
     * [SMangaUpdate.related] should be set whenever the source supports related manga.
     *
     * @since tachiyomix 1.6
     * @param manga The manga to fetch updates for.
     * @param chapters Existing chapters of the manga
     * @param fetchDetails Whether to fetch updated manga details.
     * @param fetchChapters Whether to fetch available chapters.
     */
    suspend fun getMangaUpdate(
        manga: SManga,
        chapters: List<SChapter>,
        fetchDetails: Boolean,
        fetchChapters: Boolean,
    ): SMangaUpdate

    /**
     * Get the list of pages a chapter has. Pages should be returned
     * in the expected order; the index is ignored.
     *
     * @since tachiyomix 1.6
     * @param chapter the chapter.
     * @return the pages for the chapter.
     */
    suspend fun getPageList(chapter: SChapter): List<Page>
}
