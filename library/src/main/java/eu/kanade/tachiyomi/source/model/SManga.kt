package eu.kanade.tachiyomi.source.model

import eu.kanade.tachiyomi.source.Source
import kotlinx.serialization.json.JsonObject

@Suppress("UNUSED", "PropertyName")
interface SManga {

    var url: String

    var title: String

    /**
     * Alternative titles for the manga.
     *
     * This list can include official translations, romanizations,
     * or other titles the series is known by in different regions or languages.
     *
     * @since tachiyomix 1.7
     */
    var altTitles: List<String>

    var thumbnail_url: String?

    /**
     * URL of the manga's banner image.
     *
     * Typically, a wide image shown in headers or detailed views.
     * May be `null` if the source does not provide one.
     *
     * @since tachiyomix 1.7
     */
    var banner: String?

    var artist: String?

    var author: String?

    var status: Int

    /**
     * Primary language of the manga.
     *
     * Expected to be a valid IETF BCP 47 language tag, for example:
     * * `"en"` → English
     * * `"en-US"` → English (United States)
     * * `"zh-Hant"` → Traditional Chinese
     * * `"es-419"` → Spanish (Latin America)
     * * `"mul"` → Multiple languages
     * * `"und"` → Undetermined
     *
     * If [Source.language] is not `"mul"`, any non-null value must match it.
     * A `null` value should be treated as [Source.language].
     *
     * @see Source.language
     * @see SChapter.language
     * @since tachiyomix 1.7
     */
    var language: String?

    /**
     * Sexual content rating of the manga.
     *
     * Indicates how suitable the manga's content is for different audiences, from [SexualContent.Safe] for no
     * sexual content to [SexualContent.Pornographic] for explicit content. Mostly relevant for sources with an
     * `isNsfw` marker.
     *
     * Defaults to [SexualContent.Safe].
     *
     * @since tachiyomix 1.7
     */
    var sexualContent: SexualContent

    /**
     * Source-provided rating score for the manga.
     *
     * Must be a percentile value (e.g., between 0 and 100).
     * `null` if no rating is available.
     *
     * @since tachiyomix 1.7
     */
    var score: Int?

    var description: String?

    @Deprecated("Provide SManga.genres instead")
    var genre: String?

    var genres: List<String>

    /**
     * Preferred reading mode provided by the source, or the majority from the source.
     *
     * Leave it `null` if the source provides entries of various modes and doesn't provide explicit data.
     *
     * @since tachiyomix 1.7
     */
    var readingMode: ReadingMode?

    var update_strategy: UpdateStrategy

    /**
     * Extra metadata associated with the manga.
     *
     * The JSON object is not visible to users and intended for internal or source-specific
     * purposes. Apps may define their own namespaced keys (e.g., `"mihon.*"`) for sources to populate.
     *
     * This allows apps to attach and ask for custom information without affecting the visible
     * manga data.
     *
     * @since tachiyomix 1.6
     */
    var memo: JsonObject

    var initialized: Boolean

    enum class SexualContent {
        /** No sexual themes, nudity or innuendo. */
        Safe,

        /** Innuendo, fanservice or swimwear, with intimacy only implied. */
        Suggestive,

        /** Partial nudity and obscured sex scenes. */
        Sensual,

        /** Full nudity and graphic sex scenes, short of showing penetration. */
        Erotic,

        /** Explicit sex acts made mainly for arousal. */
        Pornographic,
    }

    enum class ReadingMode {
        /** Pages read from right to left, as in most manga. */
        RightToLeft,

        /** Pages read from left to right, as in most comics. */
        LeftToRight,

        /** One continuous vertical strip, as in most webtoons. */
        LongStrip,
    }

    companion object {
        const val UNKNOWN = 0
        const val ONGOING = 1
        const val COMPLETED = 2
        const val LICENSED = 3
        const val PUBLISHING_FINISHED = 4
        const val CANCELLED = 5
        const val ON_HIATUS = 6

        fun create(): SManga = throw Exception("Stub!")
    }
}
