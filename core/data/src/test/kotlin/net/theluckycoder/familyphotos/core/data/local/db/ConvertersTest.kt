package net.theluckycoder.familyphotos.core.data.local.db

import net.theluckycoder.familyphotos.core.data.model.PlaceNames
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class ConvertersTest {

    private val converters = Converters()

    @Test
    fun `place names survive the round trip`() {
        val place = PlaceNames(
            city = mapOf("en" to "Bucharest", "ro" to "București"),
            country = mapOf("en" to "Romania", "ro" to "România"),
        )
        assertEquals(place, converters.jsonToPlaceNames(converters.placeNamesToJson(place)))
    }

    @Test
    fun `no place is a null column`() {
        assertNull(converters.placeNamesToJson(null))
        assertNull(converters.jsonToPlaceNames(null))
    }
}
