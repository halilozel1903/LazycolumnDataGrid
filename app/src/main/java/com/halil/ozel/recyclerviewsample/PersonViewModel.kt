package com.halil.ozel.recyclerviewsample

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.halil.ozel.recyclerviewsample.domain.PersonRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

@HiltViewModel
class PersonViewModel @Inject constructor(repository: PersonRepository) : ViewModel() {

    val people: StateFlow<List<Person>> = repository.getAllData()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())
}
