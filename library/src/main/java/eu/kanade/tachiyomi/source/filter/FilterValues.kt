package eu.kanade.tachiyomi.source.filter

/**
 * An immutable set of filter values, keyed by [Filter.Input.id].
 *
 * It is sparse: it holds only values that were set. A filter without an entry has its
 * [Filter.Input.default]. It is not checked against a filter list, so it may hold ids, options
 * and value types the source does not have (or no longer has); a source ignores those.
 *
 * Two instances are equal if they hold equal values for the same ids.
 *
 * @since tachiyomix 1.7
 */
@Suppress("Unused")
class FilterValues private constructor() {

    /** Ids that have a value. */
    val ids: Set<String> = throw Exception("Stub!")

    /** `true` if no id has a value. */
    fun isEmpty(): Boolean = throw Exception("Stub!")

    /** `true` if [id] has a value. */
    operator fun contains(id: String): Boolean = throw Exception("Stub!")

    /**
     * Returns the value of [filter]: the one held for its id, or [Filter.Input.default] if there
     * is none or it is of another type.
     */
    operator fun <V> get(filter: Filter.Input<V>): V = throw Exception("Stub!")

    /** Returns the value held for [id], `null` if there is none. */
    operator fun get(id: String): FilterValue? = throw Exception("Stub!")

    /** Returns the text held for [id], `null` if there is none or it is not a [FilterValue.Text]. */
    fun text(id: String): String? = throw Exception("Stub!")

    /** Returns the state held for [id], `null` if there is none or it is not a [FilterValue.Toggle]. */
    fun toggle(id: String): Boolean? = throw Exception("Stub!")

    /**
     * Returns the option chosen for [id]. `null` if no option is chosen, there is no value or it
     * is not a [FilterValue.Choice]; use [contains] to tell these apart.
     */
    fun choice(id: String): String? = throw Exception("Stub!")

    /** Returns the selection held for [id], an empty one if there is none or it is not a [FilterValue.Selection]. */
    fun selection(id: String): FilterValue.Selection = throw Exception("Stub!")

    /** Returns the order held for [id], `null` if there is none or it is not a [FilterValue.Sort]. */
    fun sort(id: String): FilterValue.Sort? = throw Exception("Stub!")

    /** Returns these values with those of [other] added, [other] winning where both have an id. */
    operator fun plus(other: FilterValues): FilterValues = throw Exception("Stub!")

    /** Returns a copy changed by [block]. */
    fun edit(block: Builder.() -> Unit): FilterValues = throw Exception("Stub!")

    override fun equals(other: Any?): Boolean = throw Exception("Stub!")

    override fun hashCode(): Int = throw Exception("Stub!")

    override fun toString(): String = throw Exception("Stub!")

    /**
     * Collects values for [FilterValues]. Setting an id again replaces its value.
     */
    class Builder internal constructor() {

        /** Sets the value of [filter]. */
        operator fun <V> set(filter: Filter.Input<V>, value: V): Unit = throw Exception("Stub!")

        /** Sets the value of the filter with [id]. */
        operator fun set(id: String, value: FilterValue): Unit = throw Exception("Stub!")

        /** Removes the value of the filter with [id], so that it has its default again. */
        fun remove(id: String): Unit = throw Exception("Stub!")

        /** Sets a [FilterValue.Text]. */
        fun text(id: String, text: String): Unit = throw Exception("Stub!")

        /** Sets a [FilterValue.Toggle]. */
        fun toggle(id: String, enabled: Boolean): Unit = throw Exception("Stub!")

        /** Sets a [FilterValue.Choice]. */
        fun choose(id: String, option: String?): Unit = throw Exception("Stub!")

        /** Adds [options] to the included options of a [FilterValue.Selection], removing them from the excluded ones. */
        fun include(id: String, vararg options: String): Unit = throw Exception("Stub!")

        /** Adds [options] to the excluded options of a [FilterValue.Selection], removing them from the included ones. */
        fun exclude(id: String, vararg options: String): Unit = throw Exception("Stub!")

        /** Sets a [FilterValue.Sort]. */
        fun sort(id: String, key: String, ascending: Boolean = false): Unit = throw Exception("Stub!")
    }

    companion object {
        /** Holds no values: every filter has its default. */
        val Empty: FilterValues = throw Exception("Stub!")
    }
}

/**
 * Returns the [FilterValues] collected by [block].
 *
 * @since tachiyomix 1.7
 */
@Suppress("Unused", "FunctionName")
fun FilterValues(block: FilterValues.Builder.() -> Unit): FilterValues = throw Exception("Stub!")
