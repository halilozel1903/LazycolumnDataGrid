package com.halil.ozel.recyclerviewsample

enum class SortOption(val label: String) {
    AGE_ASC("Age \u2191"),
    AGE_DESC("Age \u2193"),
    NAME_ASC("A-Z"),
    NAME_DESC("Z-A"),
}

/** ISO dates sort like text. The youngest person has the latest date. */
fun List<Person>.sortedWith(option: SortOption?): List<Person> = when (option) {
    null -> this
    SortOption.AGE_ASC -> sortedByDescending { it.birthDate }
    SortOption.AGE_DESC -> sortedBy { it.birthDate }
    SortOption.NAME_ASC -> sortedBy { it.fullName }
    SortOption.NAME_DESC -> sortedByDescending { it.fullName }
}
