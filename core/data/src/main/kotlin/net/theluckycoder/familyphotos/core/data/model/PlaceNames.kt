package net.theluckycoder.familyphotos.core.data.model

import androidx.compose.runtime.Immutable
import kotlinx.serialization.Serializable
import net.theluckycoder.familyphotos.core.data.utils.foldForSearch

@Immutable
@Serializable
data class PlaceNames(
    val city: Map<String, String> = emptyMap(),
    val region: Map<String, String> = emptyMap(),
    val country: Map<String, String> = emptyMap(),
) {

    fun isEmpty() = city.isEmpty() && region.isEmpty() && country.isEmpty()

    fun display(language: String): String? {
        val city = city.pick(language)
        // București is both a city and a region
        val region = region.pick(language)?.takeUnless { it.equals(city, ignoreCase = true) }
        return listOfNotNull(city, region, country.pick(language))
            .takeIf { it.isNotEmpty() }?.joinToString(", ")
    }

    fun foldedNames(): String? =
        listOf(city, region, country).flatMap { it.values }
            .map { it.foldForSearch() }.distinct()
            .takeIf { it.isNotEmpty() }?.joinToString(", ")

    private fun Map<String, String>.pick(language: String): String? =
        this[language] ?: this["en"] ?: values.firstOrNull()
}
