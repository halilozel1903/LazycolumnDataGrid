package com.halil.ozel.recyclerviewsample

import java.time.LocalDate
import java.time.Period

/**
 * Created by halilozel1903 on 11.05.2025.
 */
data class Person(
    val firstName: String,
    val lastName: String,
    /** ISO date, such as 1989-12-13. The age is calculated from it, so it never goes out of date. */
    val birthDate: String,
    val nation: String,
    val musicType: String,
    val imageUrl: String
) {
    val fullName: String get() = "$firstName $lastName"

    fun ageOn(date: LocalDate): Int = Period.between(LocalDate.parse(birthDate), date).years
}
