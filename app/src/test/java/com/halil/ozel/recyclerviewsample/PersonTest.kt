package com.halil.ozel.recyclerviewsample

import com.google.gson.Gson
import java.io.File
import java.time.LocalDate
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class PersonTest {

    private val people = Gson()
        .fromJson(File("src/main/assets/people.json").readText(), Array<Person>::class.java)
        .toList()

    @Test
    fun ageGoesUpOnTheBirthday() {
        val person = people.first().copy(birthDate = "1989-12-13")
        assertEquals(35, person.ageOn(LocalDate.of(2025, 12, 12)))
        assertEquals(36, person.ageOn(LocalDate.of(2025, 12, 13)))
    }

    @Test
    fun everyPersonHasAFlagAndASecureImage() {
        people.forEach {
            assertTrue(it.fullName, nationToFlag(it.nation).isNotEmpty())
            assertTrue(it.fullName, it.imageUrl.startsWith("https://"))
        }
    }

    @Test
    fun sortsByAgeAndName() {
        val today = LocalDate.of(2026, 1, 1)
        val ages = people.sortedWith(SortOption.AGE_ASC).map { it.ageOn(today) }
        assertEquals(ages.sorted(), ages)
        assertEquals(ages.reversed(), people.sortedWith(SortOption.AGE_DESC).map { it.ageOn(today) })
        assertEquals("Anne Marie", people.sortedWith(SortOption.NAME_ASC).first().fullName)
        assertEquals("Anne Marie", people.sortedWith(SortOption.NAME_DESC).last().fullName)
        assertEquals(people, people.sortedWith(null))
    }
}
