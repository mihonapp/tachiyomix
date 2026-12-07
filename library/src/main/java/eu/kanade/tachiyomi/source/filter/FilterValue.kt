package eu.kanade.tachiyomi.source.filter

/**
 * The value of one [Filter.Input]. Each input type has one value type.
 *
 * @since tachiyomix 1.7
 */
@Suppress("Unused")
sealed interface FilterValue {

    /** Value of a [Filter.Text]. */
    data class Text(val text: String) : FilterValue

    /** Value of a [Filter.Toggle]. */
    data class Toggle(val enabled: Boolean) : FilterValue

    /**
     * Value of a [Filter.Select].
     *
     * @property option [Filter.Option.id] of the chosen option, `null` if none is chosen.
     */
    data class Choice(val option: String?) : FilterValue

    /**
     * Value of a [Filter.MultiSelect].
     *
     * @property included [Filter.Option.id]s of the included options.
     * @property excluded [Filter.Option.id]s of the excluded options. Disjoint from [included].
     */
    data class Selection(
        val included: Set<String> = emptySet(),
        val excluded: Set<String> = emptySet(),
    ) : FilterValue

    /**
     * Value of a [Filter.Sort].
     *
     * @property key [Filter.Sort.Key.id] of the chosen key.
     * @property ascending `true` for ascending order.
     */
    data class Sort(val key: String, val ascending: Boolean) : FilterValue
}
