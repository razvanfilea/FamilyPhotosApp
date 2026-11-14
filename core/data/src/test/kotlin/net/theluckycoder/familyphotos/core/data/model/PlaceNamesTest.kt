package net.theluckycoder.familyphotos.core.data.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class PlaceNamesTest {

    private val bran = PlaceNames(
        city = mapOf("en" to "Bran", "ro" to "Bran"),
        region = mapOf("en" to "Brasov", "ro" to "Brașov"),
        country = mapOf("en" to "Romania", "ro" to "România"),
    )

    @Test
    fun `the names are in the requested language`() {
        assertEquals("Bran, Brașov, România", bran.display("ro"))
        assertEquals("Bran, Brasov, Romania", bran.display("en"))
    }

    @Test
    fun `a missing language falls back to english`() {
        assertEquals("Bran, Brasov, Romania", bran.display("de"))
    }

    @Test
    fun `without the language and english any name is used, per level`() {
        val place = PlaceNames(
            city = mapOf("ro" to "Viena"),
            country = mapOf("de" to "Österreich", "ro" to "Austria"),
        )
        assertEquals("Viena, Österreich", place.display("fr"))
        assertEquals("Viena, Austria", place.display("ro"))
    }

    @Test
    fun `levels are picked independently`() {
        val place = PlaceNames(
            city = mapOf("en" to "Vienna"),
            country = mapOf("ro" to "Austria", "en" to "Austria"),
        )
        assertEquals("Vienna, Austria", place.display("ro"))
    }

    @Test
    fun `a region named like the city is skipped`() {
        val place = PlaceNames(
            city = mapOf("ro" to "București", "en" to "Bucharest"),
            region = mapOf("ro" to "București", "en" to "Bucharest"),
            country = mapOf("ro" to "România", "en" to "Romania"),
        )
        assertEquals("București, România", place.display("ro"))
        assertEquals("Bucharest, Romania", place.display("en"))
    }

    @Test
    fun `missing levels are skipped`() {
        assertEquals("Romania", PlaceNames(country = mapOf("en" to "Romania")).display("ro"))
        assertEquals(
            "Brașov, România",
            PlaceNames(region = bran.region, country = bran.country).display("ro")
        )
        assertEquals("Bran", PlaceNames(city = bran.city).display("en"))
    }

    @Test
    fun `no names, no place`() {
        assertNull(PlaceNames().display("en"))
        assertNull(PlaceNames().foldedNames())
    }

    @Test
    fun `the folded names have every distinct name once`() {
        assertEquals("bran, brasov, romania", bran.foldedNames())
        val vienna = PlaceNames(
            city = mapOf("en" to "Vienna", "ro" to "Viena"),
            country = mapOf("en" to "Austria", "ro" to "Austria"),
        )
        assertEquals("vienna, viena, austria", vienna.foldedNames())
    }
}
