package eu.kanade.tachiyomi.source.filter

import eu.kanade.tachiyomi.source.Source

/**
 * One element of a source's filter list: an [Input] that takes a value, or a layout element
 * ([Section], [Note]).
 *
 * Filters are immutable descriptions and hold no state. The values chosen for them travel
 * separately as [FilterValues], keyed by [Input.id].
 *
 * @see Source.getFilters
 * @since tachiyomix 1.7
 */
@Suppress("Unused")
sealed class Filter {

    /**
     * A titled group of filters. Layout only: it has no id and no value.
     *
     * @property name User-facing title of the group.
     * @property filters Members of the group, in display order. Must not contain another [Section].
     */
    class Section(
        val name: String,
        val filters: List<Filter>,
    ) : Filter()

    /**
     * A line of user-facing text that belongs to the filter list as a whole or to the [Section]
     * it is in. Text about a single filter belongs in [Input.description].
     *
     * @property text The text, shown as given.
     */
    class Note(
        val text: String,
    ) : Filter()

    /**
     * A filter that takes a value.
     *
     * @param V Type of the value as a source reads it from [FilterValues.get].
     * @property id Identifies the filter within its source: the same id always denotes the same
     * filter. Must not change between extension versions or with the language of [name]. Not
     * shown to the user.
     * @property name User-facing name. Carries no identity.
     * @property default Value the filter has when [FilterValues] holds none for [id].
     * @property description Optional user-facing text about this filter, such as an input format
     * or a limitation.
     */
    sealed class Input<V>(
        val id: String,
        val name: String,
        val default: V,
        val description: String?,
    ) : Filter()

    /**
     * Free text, one line.
     *
     * @property placeholder Example input, shown while the field is empty. Not a value.
     */
    class Text(
        id: String,
        name: String,
        val placeholder: String = "",
        default: String = "",
        description: String? = null,
    ) : Input<String>(id, name, default, description)

    /**
     * An on/off switch.
     */
    class Toggle(
        id: String,
        name: String,
        default: Boolean = false,
        description: String? = null,
    ) : Input<Boolean>(id, name, default, description)

    /**
     * A choice of at most one [Option].
     *
     * The value is the id of the chosen option, or `null` when none is chosen. "None" is a state
     * of the filter, so [options] should not contain an entry such as "All" or "Any" to stand
     * for it.
     *
     * @property options The options, in display order. Ids are unique within the filter.
     * @property required `true` if an option is always chosen. Requires a non-null [default].
     */
    class Select(
        id: String,
        name: String,
        val options: List<Option>,
        default: String? = null,
        val required: Boolean = false,
        description: String? = null,
    ) : Input<String?>(id, name, default, description)

    /**
     * A choice of any number of [Option]s, each of which is included, excluded or left alone.
     *
     * @property options The options, in display order. Ids are unique within the filter.
     * @property canExclude `true` if options can be excluded. If `false`,
     * [FilterValue.Selection.excluded] is always empty.
     */
    class MultiSelect(
        id: String,
        name: String,
        val options: List<Option>,
        val canExclude: Boolean = false,
        default: FilterValue.Selection = FilterValue.Selection(),
        description: String? = null,
    ) : Input<FilterValue.Selection>(id, name, default, description)

    /**
     * The order of results: one of [keys], and a direction.
     *
     * Every ordering a source offers is a [Sort], whether or not the direction can be chosen.
     *
     * @property keys What results can be ordered by, in display order. Not empty. Ids are unique
     * within the filter.
     */
    class Sort(
        id: String,
        name: String,
        val keys: List<Key>,
        default: FilterValue.Sort = keys.first().let { FilterValue.Sort(it.id, it.ascending) },
        description: String? = null,
    ) : Input<FilterValue.Sort>(id, name, default, description) {

        /**
         * Something results can be ordered by.
         *
         * @property id Identifies the key within its filter. Normally the value the site expects.
         * @property name User-facing name.
         * @property ascending Direction the key starts in when chosen.
         * @property reversible `true` if the direction can be chosen. If `false`,
         * [FilterValue.Sort.ascending] always equals [ascending] for this key.
         */
        class Key(
            val id: String,
            val name: String,
            val ascending: Boolean = false,
            val reversible: Boolean = true,
        )
    }

    /**
     * An option of a [Select] or [MultiSelect].
     *
     * @property id Identifies the option within its filter. Normally the value the site expects
     * for it (a slug, a numeric id, a parameter value), so that it stays the same when the site
     * or the extension renames or reorders options.
     * @property name User-facing name.
     */
    class Option(
        val id: String,
        val name: String,
    )
}
